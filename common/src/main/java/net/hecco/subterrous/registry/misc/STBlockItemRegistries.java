package net.hecco.subterrous.registry.misc;

import com.google.common.collect.ImmutableSet;
import net.hecco.nexuslib.lib.dripstoneConversionRegistry.NLDripstoneConversionRegistry;
import net.hecco.nexuslib.lib.fluidInteractionRegistry.NLFluidInteractionRegistry;
import net.hecco.nexuslib.lib.loader_agnostic.toolAction.NLToolActions;
import net.hecco.nexuslib.platform.NLServices;
import net.hecco.subterrous.Subterrous;
import net.hecco.subterrous.definition.block.MiasmerHeadBlock;
import net.hecco.subterrous.definition.block.PottedCitrineRoseBlock;
import net.hecco.subterrous.definition.block.RedstoneBoreBlock;
import net.hecco.subterrous.definition.entity.dnt.DntEntity;
import net.hecco.subterrous.definition.entity.large_area_effect.LargeAreaEffectCloud;
import net.hecco.subterrous.definition.entity.large_area_effect.RedriftCloud;
import net.hecco.subterrous.definition.item.RedriftBottleItem;
import net.hecco.subterrous.definition.item.dispenser.RedriftRelatedDispenserBehavior;
import net.hecco.subterrous.platform.Services;
import net.hecco.subterrous.registry.content.*;
import net.hecco.subterrous.registry.integration.mods.DelicateDyesIntegration;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.Position;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.dispenser.BlockSource;
import net.minecraft.core.dispenser.DefaultDispenseItemBehavior;
import net.minecraft.core.dispenser.OptionalDispenseItemBehavior;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.projectile.Projectile;
import net.minecraft.world.item.DyeColor;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.ProjectileItem;
import net.minecraft.world.item.alchemy.PotionContents;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.DispenserBlock;
import net.minecraft.world.level.block.FireBlock;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.BlockSetType;
import net.minecraft.world.level.block.state.properties.WoodType;
import net.minecraft.world.level.gameevent.GameEvent;
import net.minecraft.world.level.material.Fluids;
import net.minecraft.world.phys.Vec3;

import java.util.Arrays;
import java.util.Set;

import static net.hecco.subterrous.definition.block.CitrineRoseBlock.CHARGES;

public class STBlockItemRegistries {

    public static void register() {
    }

    public static class BlockSetTypes {
        public static final BlockSetType ROOTWOOD = new BlockSetType("rootwood");
        public static final BlockSetType VIRID = new BlockSetType("virid",
                true,
                true,
                true,
                BlockSetType.PressurePlateSensitivity.EVERYTHING,
                SoundType.CHERRY_WOOD,
                SoundEvents.CHERRY_WOOD_DOOR_CLOSE,
                SoundEvents.CHERRY_WOOD_DOOR_OPEN,
                SoundEvents.CHERRY_WOOD_TRAPDOOR_CLOSE,
                SoundEvents.CHERRY_WOOD_TRAPDOOR_OPEN,
                SoundEvents.CHERRY_WOOD_PRESSURE_PLATE_CLICK_OFF,
                SoundEvents.CHERRY_WOOD_PRESSURE_PLATE_CLICK_ON,
                SoundEvents.CHERRY_WOOD_BUTTON_CLICK_OFF,
                SoundEvents.CHERRY_WOOD_BUTTON_CLICK_ON);
    }

    public static class WoodTypes {
        public static final WoodType ROOTWOOD = WoodType.register(new WoodType("rootwood", BlockSetTypes.ROOTWOOD));
        public static final WoodType VIRID = WoodType.register(new WoodType("virid", BlockSetTypes.VIRID));
    }


    public static class ToolActions {
        public static void register() {
            NLToolActions.addStrippable(STBlocks.ROOTWOOD.getBlock("rootwood_log").get(), STBlocks.ROOTWOOD.getBlock("stripped_rootwood_log").get());
            NLToolActions.addStrippable(STBlocks.ROOTWOOD.getBlock("rootwood").get(), STBlocks.ROOTWOOD.getBlock("stripped_rootwood").get());

            NLToolActions.addStrippable(STBlocks.VIRID.getBlock("virid_log").get(), STBlocks.VIRID.getBlock("stripped_virid_log").get());
            NLToolActions.addStrippable(STBlocks.VIRID.getBlock("virid_wood").get(), STBlocks.VIRID.getBlock("stripped_virid_wood").get());

//            NLToolActions.addStrippable(STBlocks.ARCHIVY_STEM.get(), STBlocks.VIRID.getBlock("stripped_virid_log").get());
//            NLToolActions.addStrippable(STBlocks.ARCHIVY_CORDON.get(), STBlocks.VIRID.getBlock("stripped_virid_wood").get());
        }
    }

    public static class DispenserActions {
        public static void register() {
            DispenserBlock.registerProjectileBehavior(STItems.SPARKGEL_ARROW.get());

            // Sparkgel - Fills Redstone Bores
            DispenserBlock.registerBehavior(STItems.SPARKGEL.get(),
                    new OptionalDispenseItemBehavior() {
                        @Override
                        protected ItemStack execute(BlockSource blockSource, ItemStack item) {
                            Level level = blockSource.level();

                            Direction direction = blockSource.state().getValue(DispenserBlock.FACING);
                            BlockPos blockpos = blockSource.pos().relative(direction);
                            BlockState blockstate = level.getBlockState(blockpos);

                            if (blockstate.is(STBlocks.REDSTONE_BORE.get())) {
                                if (blockstate.getValue(RedstoneBoreBlock.CHARGES) < RedstoneBoreBlock.MAX_CHARGES) {
                                    RedstoneBoreBlock.chargeBore(null, level, blockpos, blockstate);
                                    item.shrink(1);
                                    this.setSuccess(true);
                                } else this.setSuccess(false);

                                return item;
                            } else return super.execute(blockSource, item);
                        }
                    }
            );

            // DNT - dispense
            DispenserBlock.registerBehavior(STBlocks.DNT.get(), new DefaultDispenseItemBehavior() {
                protected ItemStack execute(BlockSource source, ItemStack stack) {
                    Level level = source.level();
                    BlockPos blockpos = source.pos().relative(source.state().getValue(DispenserBlock.FACING));

                    DntEntity dnt = new DntEntity(level, (double) blockpos.getX() + 0.5, blockpos.getY(), (double) blockpos.getZ() + 0.5, null);
                    level.addFreshEntity(dnt);
                    level.playSound(null, dnt.getX(), dnt.getY(), dnt.getZ(), STSounds.DNT_PRIMED.get(), SoundSource.BLOCKS, 1.0F, 1.0F);
                    level.gameEvent(null, GameEvent.ENTITY_PLACE, blockpos);
                    stack.shrink(1);
                    return stack;
                }
            });

            // Redrift Bottle - Dispense or Dispense with Miasmer Head
            DispenserBlock.registerBehavior(STItems.REDRIFT_BOTTLE.get(), new RedriftRelatedDispenserBehavior() {
                @Override
                protected Projectile createProjectile(Level level, Position position, ItemStack item, Direction direction) {
                    return RedriftBottleItem.throwPotion(level, item, new Vec3(position.x(), position.y(), position.z()), null);
                }

                @Override
                protected boolean checkMiasmerHead(BlockSource blockSource, ItemStack item) {
                    ServerLevel level = blockSource.level();
                    Direction direction = blockSource.state().getValue(DispenserBlock.FACING);

                    if (direction == Direction.UP) {
                        BlockPos up = blockSource.pos().relative(direction);
                        BlockState state = level.getBlockState(up);
                        if (state.getBlock() == STBlocks.MIASMER_HEAD.get()) {
                            level.playSound(
                                    null,
                                    blockSource.pos(),
                                    STSounds.MIASMER_HEAD_RELEASE_REDRIFT.get(),
                                    SoundSource.BLOCKS,
                                    2.0F,
                                    1.2F + (level.random.nextFloat()/8)
                            );
                            level.gameEvent(null, GameEvent.BLOCK_ACTIVATE, blockSource.pos());

                            Direction direction2 = state.getValue(MiasmerHeadBlock.FACING);

                            RedriftCloud cloud = RedriftCloud.createAtPos(level, up.getX() + 0.5F, up.getY(), up.getZ() + 0.5F);

                            cloud.setRadius(0.5F);
                            cloud.setWaitTime(0);
                            cloud.setRadiusPerTick(cloud.getRadius() * 5 / (float)cloud.getDuration());
                            cloud.setDuration(250);
                            cloud.setParticleEndOffset(450);
                            cloud.setPresetVeloc(Vec3.directionFromRotation(0, direction2.toYRot()).scale(0.04));
                            cloud.addEffect(new MobEffectInstance(STEffects.RED_FEVER, 800));
                            cloud.setParticle(STParticles.REDRIFT_CLOUD.get());
                            cloud.setSecondaryParticle(STParticles.REDRIFT_FLECKS.get());

                            level.addFreshEntity(cloud);

                            return false;
                        }
                    }

                    return true;
                }
            });

            // Billowing Potion - Dispense or Dispense with Miasmer Head
            DispenserBlock.registerBehavior(STItems.BILLOWING_POTION.get(), new RedriftRelatedDispenserBehavior() {
                @Override
                protected Projectile createProjectile(Level level, Position position, ItemStack item, Direction direction) {
                    return ((ProjectileItem)item.getItem()).asProjectile(level, position, item, direction);
                }

                @Override
                protected boolean checkMiasmerHead(BlockSource blockSource, ItemStack item) {
                    ServerLevel level = blockSource.level();
                    Direction direction = blockSource.state().getValue(DispenserBlock.FACING);

                    if (direction == Direction.UP) {
                        BlockPos up = blockSource.pos().relative(direction);
                        BlockState state = level.getBlockState(up);
                        if (state.getBlock() == STBlocks.MIASMER_HEAD.get()) {
                            Direction direction2 = state.getValue(MiasmerHeadBlock.FACING);
                            PotionContents potioncontents = item.getOrDefault(DataComponents.POTION_CONTENTS, PotionContents.EMPTY);

                            if (potioncontents.hasEffects()) {
                                level.playSound(
                                        null,
                                        blockSource.pos(),
                                        STSounds.MIASMER_HEAD_RELEASE_REDRIFT.get(),
                                        SoundSource.BLOCKS,
                                        2.0F,
                                        1.2F + (level.random.nextFloat()/8)
                                );
                                level.gameEvent(null, GameEvent.BLOCK_ACTIVATE, blockSource.pos());

                                LargeAreaEffectCloud cloud = LargeAreaEffectCloud.createAtPos(level, up.getX() + 0.5F, up.getY(), up.getZ() + 0.5F);

                                cloud.setRadius(1F);
                                cloud.setWaitTime(4);
                                cloud.setRadiusPerTick(cloud.getRadius() * 5 / (float)cloud.getDuration());
                                cloud.setDuration(350);
                                cloud.setPotionContents(potioncontents);
                                cloud.setPresetVeloc(Vec3.directionFromRotation(0, direction2.toYRot()).scale(0.04));

                                level.addFreshEntity(cloud);

                                return false;
                            }
                        }
                    }

                    return true;
                }
            });
        }
    }

    public static class Flammables {
        private static final int[] LOG = new int[]{5, 5};
        private static final int[] PLANKS = new int[]{5, 20};
        private static final int[] FOLIAGE = new int[]{30, 60};
        private static final int[] LICHEN = new int[]{15, 100};

        public static void register() {
            FireBlock fire = (FireBlock) Blocks.FIRE;
            // Logs + Wood
            fire.setFlammable(STBlocks.ROOTWOOD.getBlock("rootwood_log").get(), LOG[0], LOG[1]);
            fire.setFlammable(STBlocks.ROOTWOOD.getBlock("rootwood").get(), LOG[0], LOG[1]);
            fire.setFlammable(STBlocks.ROOTWOOD.getBlock("stripped_rootwood_log").get(), LOG[0], LOG[1]);
            fire.setFlammable(STBlocks.ROOTWOOD.getBlock("stripped_rootwood").get(), LOG[0], LOG[1]);

            fire.setFlammable(STBlocks.VIRID.getBlock("virid_log").get(), LOG[0], LOG[1]);
            fire.setFlammable(STBlocks.VIRID.getBlock("virid_wood").get(), LOG[0], LOG[1]);
            fire.setFlammable(STBlocks.VIRID.getBlock("stripped_virid_log").get(), LOG[0], LOG[1]);
            fire.setFlammable(STBlocks.VIRID.getBlock("stripped_virid_wood").get(), LOG[0], LOG[1]);

//            fire.setFlammable(STBlocks.ARCHIVY_CORDON.get(), LOG[0], LOG[1]);
//            fire.setFlammable(STBlocks.ARCHIVY_STEM.get(), LOG[0], LOG[1]);

            // Planks + Plank"like"
            fire.setFlammable(STBlocks.ROOTWOOD.getBlock("rootwood_planks").get(), PLANKS[0], PLANKS[1]);
            fire.setFlammable(STBlocks.ROOTWOOD.getBlock("rootwood_stairs").get(), PLANKS[0], PLANKS[1]);
            fire.setFlammable(STBlocks.ROOTWOOD.getBlock("rootwood_slab").get(), PLANKS[0], PLANKS[1]);
            fire.setFlammable(STBlocks.ROOTWOOD.getBlock("rootwood_fence").get(), PLANKS[0], PLANKS[1]);
            fire.setFlammable(STBlocks.ROOTWOOD.getBlock("rootwood_fence_gate").get(), PLANKS[0], PLANKS[1]);

            fire.setFlammable(STBlocks.VIRID.getBlock("virid_planks").get(), PLANKS[0], PLANKS[1]);
            fire.setFlammable(STBlocks.VIRID.getBlock("virid_stairs").get(), PLANKS[0], PLANKS[1]);
            fire.setFlammable(STBlocks.VIRID.getBlock("virid_slab").get(), PLANKS[0], PLANKS[1]);
            fire.setFlammable(STBlocks.VIRID.getBlock("virid_fence").get(), PLANKS[0], PLANKS[1]);
            fire.setFlammable(STBlocks.VIRID.getBlock("virid_fence_gate").get(), PLANKS[0], PLANKS[1]);

            // Foliages (30, 60)
            fire.setFlammable(STBlocks.WHITE_AZALEA_LEAVES.get(), FOLIAGE[0], FOLIAGE[1]);
            fire.setFlammable(STBlocks.WHITE_AZALEA.get(), FOLIAGE[0], FOLIAGE[1]);
            fire.setFlammable(STBlocks.YELLOW_AZALEA_LEAVES.get(), FOLIAGE[0], FOLIAGE[1]);
            fire.setFlammable(STBlocks.YELLOW_AZALEA.get(), FOLIAGE[0], FOLIAGE[1]);

            // Lichen
            fire.setFlammable(STBlocks.OCHRE_LICHEN.get(), LICHEN[0], LICHEN[1]);
            fire.setFlammable(STBlocks.RUFOUS_LICHEN.get(), LICHEN[0], LICHEN[1]);
            fire.setFlammable(STBlocks.VERDANT_LICHEN.get(), LICHEN[0], LICHEN[1]);
            fire.setFlammable(STBlocks.BICE_LICHEN.get(), LICHEN[0], LICHEN[1]);

            fire.setFlammable(STBlocks.GLOW_ISIDIA.get(), LICHEN[0], LICHEN[1]);
            fire.setFlammable(STBlocks.OCHRE_ISIDIA.get(), LICHEN[0], LICHEN[1]);
            fire.setFlammable(STBlocks.RUFOUS_ISIDIA.get(), LICHEN[0], LICHEN[1]);
            fire.setFlammable(STBlocks.VERDANT_ISIDIA.get(), LICHEN[0], LICHEN[1]);
            fire.setFlammable(STBlocks.BICE_ISIDIA.get(), LICHEN[0], LICHEN[1]);
        }
    }

    public static class PoIs {
        public static void register() {
            NLServices.REGISTRY.registerPoiType(Subterrous.MOD_ID, "inventory_node",
                    Arrays.stream(DyeColor.values()).limit(16).flatMap(color -> STBlocks.INVENTORY_NODES.get(color).get().getStateDefinition().getPossibleStates().stream()).collect(ImmutableSet.toImmutableSet())
                    , 1, 1);
            NLServices.REGISTRY.registerPoiType(Subterrous.MOD_ID, "inventory_node_delicate_dyes",
                    DelicateDyesIntegration.INVENTORY_NODES.values().stream().flatMap(block -> block.get().getStateDefinition().getPossibleStates().stream()).collect(ImmutableSet.toImmutableSet())
                    , 1, 1);
            NLServices.REGISTRY.registerPoiType(Subterrous.MOD_ID, "citrine_rose",
                    Set.of(
                            STBlocks.CITRINE_ROSE.get().defaultBlockState().setValue(CHARGES, 1),
                            STBlocks.CITRINE_ROSE.get().defaultBlockState().setValue(CHARGES, 2),
                            STBlocks.CITRINE_ROSE.get().defaultBlockState().setValue(CHARGES, 3),
                            STBlocks.CITRINE_ROSE.get().defaultBlockState().setValue(CHARGES, 4),
                            STBlocks.CITRINE_ROSE.get().defaultBlockState().setValue(CHARGES, 5),
                            STBlocks.CITRINE_ROSE.get().defaultBlockState().setValue(CHARGES, 6),
                            STBlocks.CITRINE_ROSE.get().defaultBlockState().setValue(CHARGES, 7),
                            STBlocks.CITRINE_ROSE.get().defaultBlockState().setValue(CHARGES, 8),
                            STBlocks.POTTED_CITRINE_ROSE.get().defaultBlockState().setValue(PottedCitrineRoseBlock.CHARGES, 1),
                            STBlocks.POTTED_CITRINE_ROSE.get().defaultBlockState().setValue(PottedCitrineRoseBlock.CHARGES, 2),
                            STBlocks.POTTED_CITRINE_ROSE.get().defaultBlockState().setValue(PottedCitrineRoseBlock.CHARGES, 3),
                            STBlocks.POTTED_CITRINE_ROSE.get().defaultBlockState().setValue(PottedCitrineRoseBlock.CHARGES, 4),
                            STBlocks.POTTED_CITRINE_ROSE.get().defaultBlockState().setValue(PottedCitrineRoseBlock.CHARGES, 5),
                            STBlocks.POTTED_CITRINE_ROSE.get().defaultBlockState().setValue(PottedCitrineRoseBlock.CHARGES, 6),
                            STBlocks.POTTED_CITRINE_ROSE.get().defaultBlockState().setValue(PottedCitrineRoseBlock.CHARGES, 7),
                            STBlocks.POTTED_CITRINE_ROSE.get().defaultBlockState().setValue(PottedCitrineRoseBlock.CHARGES, 8)
                    )
                    , 1, 1);
        }
    }

    public static class FluidInteractions {
        public static void register() {
            if (Services.CONFIG.getBoolConfigValue("moreWaterLavaStoneGeneration")) {
                NLFluidInteractionRegistry.add(((fluid, level, pos) -> {
                    if (NLFluidInteractionRegistry.isLavaAndContactsWater(fluid, level, pos)) {
                        if (Arrays.stream(Direction.values()).anyMatch(dir -> level.getBlockState(pos.relative(dir)).is(Blocks.POWDER_SNOW))) {
                            level.setBlockAndUpdate(pos, Blocks.TUFF.defaultBlockState());
                            return NLFluidInteractionRegistry.fizzAndFinish(level, pos);
                        }
                    }
                    return false;
                }));

                NLFluidInteractionRegistry.add(((fluid, level, pos) -> {
                    if (NLFluidInteractionRegistry.isLavaAndContactsWater(fluid, level, pos)) {
                        if (level.getBlockState(pos.above()).is(Blocks.DEEPSLATE) && Arrays.stream(Direction.values()).anyMatch(dir -> level.getBlockState(pos.relative(dir)).is(Blocks.MAGMA_BLOCK))) {
                            level.setBlockAndUpdate(pos, Blocks.COBBLED_DEEPSLATE.defaultBlockState());
                            return NLFluidInteractionRegistry.fizzAndFinish(level, pos);
                        }
                    }
                    return false;
                }));

                NLFluidInteractionRegistry.add(((fluid, level, pos) -> {
                    if (NLFluidInteractionRegistry.isLavaAndContactsWater(fluid, level, pos)) {
                        int quartzCount = 0;
                        for (Direction direction : Direction.values()) {
                            if (level.getBlockState(pos.relative(direction)).is(STTags.BlockTags.QUARTZ_STONE_FORMING)) {
                                quartzCount++;
                            }
                        }
                        if (quartzCount > 0 && Arrays.stream(Direction.values()).anyMatch(dir -> level.getBlockState(pos.relative(dir)).is(Blocks.MAGMA_BLOCK))) {
                            level.setBlockAndUpdate(pos, STBlocks.GABBRO.getBlock("gabbro").get().defaultBlockState());
                            return NLFluidInteractionRegistry.fizzAndFinish(level, pos);
                        }
                        switch (quartzCount) {
                            case 0 -> {
                                return false;
                            }
                            case 1 -> level.setBlockAndUpdate(pos, Blocks.DIORITE.defaultBlockState());
                            default -> level.setBlockAndUpdate(pos, Blocks.GRANITE.defaultBlockState());
                        }
                        return NLFluidInteractionRegistry.fizzAndFinish(level, pos);
                    }
                    return false;
                }));
            }
        }
    }

    public static class DripstoneConversions {
        public static void register() {
            NLDripstoneConversionRegistry.add(STBlocks.MARL.get(), Fluids.WATER, Blocks.CALCITE.defaultBlockState());
        }
    }
}
