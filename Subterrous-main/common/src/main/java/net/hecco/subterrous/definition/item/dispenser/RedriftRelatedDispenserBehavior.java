package net.hecco.subterrous.definition.item.dispenser;

import net.minecraft.core.Direction;
import net.minecraft.core.Position;
import net.minecraft.core.dispenser.BlockSource;
import net.minecraft.core.dispenser.DefaultDispenseItemBehavior;
import net.minecraft.world.entity.projectile.Projectile;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.ProjectileItem;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.DispenserBlock;
import net.minecraft.world.level.block.LevelEvent;

public abstract class RedriftRelatedDispenserBehavior extends DefaultDispenseItemBehavior {
    public RedriftRelatedDispenserBehavior() {

    }

    public ItemStack execute(BlockSource blockSource, ItemStack item) {
        boolean pass = this.checkMiasmerHead(blockSource, item);

        if (pass) {
            ProjectileItem.DispenseConfig dispenseConfig = ProjectileItem.DispenseConfig.DEFAULT;
            Level level = blockSource.level();
            Direction direction = blockSource.state().getValue(DispenserBlock.FACING);
            Position position = dispenseConfig.positionFunction().getDispensePosition(blockSource, direction);
            Projectile projectile = createProjectile(level, position, item, direction);
            projectile.shoot(direction.getStepX(), direction.getStepY(), direction.getStepZ(), dispenseConfig.power(), dispenseConfig.uncertainty());
            level.addFreshEntity(projectile);
        }

        item.shrink(1);
        return item;
    }

    protected void playSound(BlockSource blockSource) {
        blockSource.level().levelEvent(ProjectileItem.DispenseConfig.DEFAULT.overrideDispenseEvent().orElse(LevelEvent.SOUND_DISPENSER_PROJECTILE_LAUNCH), blockSource.pos(), 0);
    }

    /**
     * Return false to prevent creating a bottle.
     */
    protected boolean checkMiasmerHead(BlockSource blockSource, ItemStack item) {
        return false;
    }

    protected Projectile createProjectile(Level level, Position position, ItemStack item, Direction direction) {
        return null;
    }
}
