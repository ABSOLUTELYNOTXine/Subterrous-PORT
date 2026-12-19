package net.hecco.subterrous.definition.block.entity;

import net.hecco.subterrous.registry.content.STBlockEntities;
import net.minecraft.core.BlockPos;
import net.minecraft.core.HolderLookup;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ClientGamePacketListener;
import net.minecraft.network.protocol.game.ClientboundBlockEntityDataPacket;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;

public class RedstoneHeartBlockEntity extends BlockEntity {

    public long nextResetGameTime = 0;
    public long nextPulseGameTime = 0;

    public long nextAmbientSound = 0;

    public RedstoneHeartBlockEntity(BlockPos pos, BlockState blockState) {
        super(STBlockEntities.REDSTONE_HEART.get(), pos, blockState);
    }


    @Override
    protected void saveAdditional(CompoundTag tag, HolderLookup.Provider registries) {
        super.saveAdditional(tag, registries);
        if (nextResetGameTime != 0) {
            tag.putLong("nextResetGameTime", nextResetGameTime);
        }
        if (nextPulseGameTime != 0) {
            tag.putLong("nextPulseGameTime", nextPulseGameTime);
        }
    }

    @Override
    protected void loadAdditional(CompoundTag tag, HolderLookup.Provider registries) {
        if (tag.contains("nextResetGameTime")) {
            nextResetGameTime = tag.getLong("nextResetGameTime");
        }
        if (tag.contains("nextPulseGameTime")) {
            nextPulseGameTime = tag.getLong("nextPulseGameTime");
        }
        super.loadAdditional(tag, registries);
    }

    @Override
    public CompoundTag getUpdateTag(HolderLookup.Provider registries) {
        CompoundTag tag = super.getUpdateTag(registries);
        if (nextResetGameTime != 0) {
            tag.putLong("nextResetGameTime", nextResetGameTime);
        }
        if (nextPulseGameTime != 0) {
            tag.putLong("nextPulseGameTime", nextPulseGameTime);
        }
        return tag;
    }

    @Override
    public Packet<ClientGamePacketListener> getUpdatePacket() {
        return ClientboundBlockEntityDataPacket.create(this);
    }
}
