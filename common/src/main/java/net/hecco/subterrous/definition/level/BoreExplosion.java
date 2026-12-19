package net.hecco.subterrous.definition.level;

import com.mojang.datafixers.util.Pair;
import net.hecco.subterrous.Subterrous;
import net.hecco.subterrous.registry.content.STParticles;
import net.hecco.subterrous.registry.content.STSounds;
import net.hecco.subterrous.registry.misc.STBlockItemRegistries;
import net.hecco.subterrous.registry.misc.STDataRegistries;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.core.registries.Registries;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.util.Mth;
import net.minecraft.util.RandomSource;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Explosion;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.BeehiveBlock;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.entity.BeehiveBlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class BoreExplosion {
    private static final int MIN_SIZE = 1;
    private static final int MAX_SIZE = 3;
    private static final float MAX_EXPL_POW = 6.0F;
    private static final Map<Direction, Direction> X_VECTOR;
    private static final Map<Direction, Direction> Y_VECTOR;
    private static final Map<Direction, Direction> Z_VECTOR;

    private final Level level;
    private final BlockPos origin_pos;
    private final BlockPos target_start;
    private final Direction facing_dir;
    private final Direction opposite_dir;
    private final RandomSource random;
    private final int size;
    private final boolean ignore_blast_resist;

    private final Explosion dummy_explosion;

    private final List<Pair<ItemStack, BlockPos>> stackList;
    private final List<BlockPos> noBlowList;
    private final List<Entity> entityList;

    public BoreExplosion(Level level, BlockPos origin_pos, Direction dir, RandomSource random, int size) {
        this.level = level;
        this.origin_pos = origin_pos;
        this.facing_dir = dir;
        this.random = random;
        this.size = Math.clamp(size, MIN_SIZE, MAX_SIZE);
        this.ignore_blast_resist = false;

        this.target_start = this.origin_pos.relative(dir);
        this.opposite_dir = this.facing_dir.getOpposite();

        this.dummy_explosion = new Explosion(level, null,
                this.origin_pos.getX(), this.origin_pos.getY(), this.origin_pos.getZ(), 1.0F, false, Explosion.BlockInteraction.DESTROY);

        this.stackList = new ArrayList<>();
        this.entityList = new ArrayList<>();
        this.noBlowList = new ArrayList<>();
    }

    public void explode() {
        float vol = 0.5F;
        float pitch = 2.0F;
        float dmg_falloff = 8.0F;
        float dmg_dist = 1.0F;

        switch (this.size) {
            case 1: {
                doOneExplode(this.target_start, 0.0F);
            }
            break;

            case 2: {
                do3x3SquareExplode(this.target_start, 0.0F);
                do3x3SquareExplode(this.target_start.relative(this.facing_dir, 1), 0.2F);
                do3x3PlusExplode(this.target_start.relative(this.facing_dir, 2), 0.0F);
                do3x3PlusExplode(this.target_start.relative(this.facing_dir, 3), 0.3F);
                doOneExplode(this.target_start.relative(this.facing_dir, 4), 0.3F);

                vol = 2.0F;
                pitch = 1.0F;
                dmg_falloff = 14.0F;
                dmg_dist = 5.0F;
            }
            break;

            case 3: {
                do5x5CircleExplode(this.target_start, 0.0F);
                do5x5CircleExplode(this.target_start.relative(this.facing_dir, 1), 0.0F);
                do5x5CircleExplode(this.target_start.relative(this.facing_dir, 2), 0.1F);
                doDiamondExplode(this.target_start.relative(this.facing_dir, 3), 0.1F);
                do3x3SquareExplode(this.target_start.relative(this.facing_dir, 4), 0.2F);
                do3x3PlusExplode(this.target_start.relative(this.facing_dir, 5), 0.3F);
                doOneExplode(this.target_start.relative(this.facing_dir, 6), 0.2F);

                vol = 4.0F;
                pitch = 1.0F;
                dmg_falloff = 20.0F;
                dmg_dist = 7.0F;
            }
            break;

            default : {
                Subterrous.LOGGER.error("Unable to create a BoreExplosion at {} due to an invalid size! This should NEVER happen...", this.origin_pos.toString());
                return;
            }
        }

        if (!this.stackList.isEmpty()) {
            for (Pair<ItemStack, BlockPos> pair : this.stackList) {
                Block.popResource(this.level, pair.getSecond(), pair.getFirst());
            }
        }

        if (!this.entityList.isEmpty()) {
            for (Entity entity : this.entityList) {
                DamageSource damagesource = new DamageSource(
                        this.level.registryAccess()
                                .registryOrThrow(Registries.DAMAGE_TYPE)
                                .getHolderOrThrow(STDataRegistries.DamageTypes.REDSTONE_BORE), Vec3.atCenterOf(this.origin_pos));

                float f = (float)(entity.getX() - (this.origin_pos.getX() + 0.5));
                float f1 = (float)(entity.getY() - (this.origin_pos.getY() + 0.5));
                float f2 = (float)(entity.getZ() - (this.origin_pos.getZ() + 0.5));
                double sqrt = (dmg_dist - Mth.sqrt(f * f + f1 * f1 + f2 * f2)) / dmg_dist;

                double dmger = dmg_falloff * sqrt;
                //Subterrous.LOGGER.warn(String.valueOf(dmger));
                entity.hurt(damagesource, (float)Math.clamp(dmger, 2.0, dmg_falloff));
            }
        }

        this.level.playSound(null, this.origin_pos, STSounds.SPARKGEL_EXPLOSION.get(), SoundSource.BLOCKS, vol, (pitch + (this.level.random.nextFloat() - this.level.random.nextFloat()) * 0.2F) * 0.7F);
        this.level.playSound(null, this.origin_pos, STSounds.REDSTONE_BORE_SUCCEED.get(), SoundSource.BLOCKS, 1.0F, 1.0F);
        if (!this.level.isClientSide) {
            ((ServerLevel)this.level).sendParticles(STParticles.SPARK_EXPLOSION.get(), this.target_start.getX() + 0.5, this.target_start.getY() + 0.5, this.target_start.getZ() + 0.5, 1, 0.0, 0.0, 0.0, 0.0);
            ((ServerLevel)this.level).sendParticles(ParticleTypes.LARGE_SMOKE, this.target_start.getX() + 0.5, this.target_start.getY() + 0.5, this.target_start.getZ() + 0.5, 5, 0.0, 0.0, 0.0, 0.3);
            ((ServerLevel)this.level).sendParticles(ParticleTypes.WHITE_SMOKE, this.target_start.getX() + 0.5, this.target_start.getY() + 0.5, this.target_start.getZ() + 0.5, 5, 0.0, 0.0, 0.0, 0.3);
            if (this.size > 1) {
                BlockPos fn1b = this.target_start.relative(this.facing_dir, 2);
                ((ServerLevel)this.level).sendParticles(STParticles.SPARK_EXPLOSION_EMITTER.get(), fn1b.getX() + 0.5, fn1b.getY() + 0.5, fn1b.getZ() + 0.5, 1, 0.0, 0.0, 0.0, 0.0);
                ((ServerLevel)this.level).sendParticles(ParticleTypes.LARGE_SMOKE, fn1b.getX() + 0.5, fn1b.getY() + 0.5, fn1b.getZ() + 0.5, 20, 0.0, 0.0, 0.0, 0.3);
                ((ServerLevel)this.level).sendParticles(ParticleTypes.WHITE_SMOKE, fn1b.getX() + 0.5, fn1b.getY() + 0.5, fn1b.getZ() + 0.5, 20, 0.0, 0.0, 0.0, 0.3);
            }
            if (this.size == 3) {
                BlockPos fn1a = this.target_start.relative(this.facing_dir, 4);
                ((ServerLevel)this.level).sendParticles(STParticles.SPARK_EXPLOSION_EMITTER.get(), fn1a.getX() + 0.5, fn1a.getY() + 0.5, fn1a.getZ() + 0.5, 1, 0.0, 0.0, 0.0, 0.0);
                ((ServerLevel)this.level).sendParticles(ParticleTypes.LARGE_SMOKE, fn1a.getX() + 0.5, fn1a.getY() + 0.5, fn1a.getZ() + 0.5, 40, 0.0, 0.0, 0.0, 0.3);
                ((ServerLevel)this.level).sendParticles(ParticleTypes.WHITE_SMOKE, fn1a.getX() + 0.5, fn1a.getY() + 0.5, fn1a.getZ() + 0.5, 40, 0.0, 0.0, 0.0, 0.3);
            }
        }
    }

    private void do5x5CircleExplode(BlockPos pos, float min_decay_chance) {
        tryBreak(pos, this.level.getBlockState(pos));

        Direction next_up;
        for (Direction dir : Direction.values()) {
            if (dir != this.opposite_dir && dir != this.facing_dir) {
                next_up = getRelativeDir(this.facing_dir, dir);
                tryBreak(pos.relative(dir, 1), this.level.getBlockState(pos.relative(dir, 1)));
                tryBreak(pos.relative(dir, 2), this.level.getBlockState(pos.relative(dir, 2)));

                tryBreak(pos.relative(dir).relative(next_up), this.level.getBlockState(pos.relative(dir).relative(next_up)));
                if (this.random.nextFloat() >= min_decay_chance) tryBreak(pos.relative(dir, 2).relative(next_up), this.level.getBlockState(pos.relative(dir, 2).relative(next_up)));
                if (this.random.nextFloat() >= min_decay_chance) tryBreak(pos.relative(dir, -2).relative(next_up), this.level.getBlockState(pos.relative(dir, -2).relative(next_up)));
            }
        }
    }

    private void doDiamondExplode(BlockPos pos, float min_decay_chance) {
        tryBreak(pos, this.level.getBlockState(pos));

        Direction next_up;
        for (Direction dir : Direction.values()) {
            if (dir != this.opposite_dir && dir != this.facing_dir) {
                next_up = getRelativeDir(this.facing_dir, dir);
                tryBreak(pos.relative(dir, 1), this.level.getBlockState(pos.relative(dir, 1)));

                if (this.random.nextFloat() >= min_decay_chance) tryBreak(pos.relative(dir, 2), this.level.getBlockState(pos.relative(dir, 2)));
                tryBreak(pos.relative(dir).relative(next_up), this.level.getBlockState(pos.relative(dir).relative(next_up)));
            }
        }
    }

    private void do3x3SquareExplode(BlockPos pos, float min_decay_chance) {
        tryBreak(pos, this.level.getBlockState(pos));

        Direction next_up;
        for (Direction dir : Direction.values()) {
            if (dir != this.opposite_dir && dir != this.facing_dir) {
                next_up = getRelativeDir(this.facing_dir, dir);
                tryBreak(pos.relative(dir), this.level.getBlockState(pos.relative(dir)));
                if (this.random.nextFloat() >= min_decay_chance) tryBreak(pos.relative(dir).relative(next_up), this.level.getBlockState(pos.relative(dir).relative(next_up)));
            }
        }
    }

    private void do3x3PlusExplode(BlockPos pos, float min_decay_chance) {
        tryBreak(pos, this.level.getBlockState(pos));

        for (Direction dir : Direction.values()) {
            if (dir != this.opposite_dir && dir != this.facing_dir) {
                if (this.random.nextFloat() >= min_decay_chance) tryBreak(pos.relative(dir), this.level.getBlockState(pos.relative(dir)));
            }
        }
    }

    private void doOneExplode(BlockPos pos, float min_decay_chance) {
        if (this.random.nextFloat() >= min_decay_chance) tryBreak(pos, this.level.getBlockState(pos));
    }

    private void tryBreak(BlockPos pos, BlockState state) {
        if (this.ignore_blast_resist || (state.getBlock().getExplosionResistance() <= MAX_EXPL_POW && !this.noBlowList.contains(pos.relative(this.opposite_dir)))) {
            disgustingChecks(pos, state);
            state.onExplosionHit(this.level, pos, this.dummy_explosion, (stack, targeterPos) -> addOrAppendStack(this.stackList, stack, targeterPos));

            List<Entity> quick = this.level.getEntitiesOfClass(Entity.class, new AABB(pos));
            if (!quick.isEmpty()) {
                for (Entity ent : quick) { if (!this.entityList.contains(ent)) this.entityList.add(ent); }
            }
        }
        else this.noBlowList.add(pos);
    }

    // Because of COURSE there's going to be weird stuff like Mojang making beehives act stupid and bad and stupid. Add any similar adhoc checks here
    private void disgustingChecks(BlockPos pos, BlockState state) {
        Block block = state.getBlock();

        if (block instanceof BeehiveBlock why) {
            why.releaseBeesAndResetHoneyLevel(level, state, pos, null, BeehiveBlockEntity.BeeReleaseStatus.EMERGENCY);
        }
    }

    private static void addOrAppendStack(List<Pair<ItemStack, BlockPos>> drops, ItemStack stack, BlockPos pos) {
        for(int i = 0; i < drops.size(); ++i) {
            Pair<ItemStack, BlockPos> pair = drops.get(i);
            ItemStack itemstack = pair.getFirst();
            if (ItemEntity.areMergable(itemstack, stack)) {
                drops.set(i, Pair.of(ItemEntity.merge(itemstack, stack, 16), pair.getSecond()));
                if (stack.isEmpty()) return;
            }
        }
        drops.add(Pair.of(stack, pos));
    }

    private static Direction getRelativeDir(Direction original_dir, Direction target_dir) {
        if (original_dir == Direction.EAST || original_dir == Direction.WEST) return X_VECTOR.getOrDefault(target_dir, original_dir);
        else if (original_dir == Direction.UP || original_dir == Direction.DOWN) return Y_VECTOR.getOrDefault(target_dir, original_dir);
        return Z_VECTOR.getOrDefault(target_dir, original_dir);
    }

    static {
        // EAST - WEST
        X_VECTOR = Map.of(
                Direction.UP, Direction.NORTH,
                Direction.NORTH, Direction.DOWN,
                Direction.DOWN, Direction.SOUTH,
                Direction.SOUTH, Direction.UP
        );
        // UP - DOWN
        Y_VECTOR = Map.of(
                Direction.NORTH, Direction.EAST,
                Direction.EAST, Direction.SOUTH,
                Direction.SOUTH, Direction.WEST,
                Direction.WEST, Direction.NORTH
        );
        // NORTH - SOUTH
        Z_VECTOR = Map.of(
                Direction.UP, Direction.WEST,
                Direction.WEST, Direction.DOWN,
                Direction.DOWN, Direction.EAST,
                Direction.EAST, Direction.UP
        );
    }
}
