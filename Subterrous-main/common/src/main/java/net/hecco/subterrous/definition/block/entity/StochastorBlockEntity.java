package net.hecco.subterrous.definition.block.entity;

import net.hecco.subterrous.registry.content.STBlockEntities;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.HolderLookup;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ClientGamePacketListener;
import net.minecraft.network.protocol.game.ClientboundBlockEntityDataPacket;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;

public class StochastorBlockEntity extends BlockEntity {

    public int leftPowerOutput = 0;
    public int centerPowerOutput = 0;
    public int rightPowerOutput = 0;

    public StochastorBlockEntity(BlockPos pos, BlockState blockState) {
        super(STBlockEntities.STOCHASTOR.get(), pos, blockState);
    }

    @Override
    protected void saveAdditional(CompoundTag tag, HolderLookup.Provider registries) {
        super.saveAdditional(tag, registries);
        tag.putInt("leftPowerOutput", leftPowerOutput);
        tag.putInt("centerPowerOutput", centerPowerOutput);
        tag.putInt("rightPowerOutput", rightPowerOutput);
    }

    @Override
    public CompoundTag getUpdateTag(HolderLookup.Provider registries) {
        CompoundTag tag = super.getUpdateTag(registries);
        tag.putInt("leftPowerOutput", leftPowerOutput);
        tag.putInt("centerPowerOutput", centerPowerOutput);
        tag.putInt("rightPowerOutput", rightPowerOutput);
        return tag;
    }

    @Override
    public Packet<ClientGamePacketListener> getUpdatePacket() {
        return ClientboundBlockEntityDataPacket.create(this);
    }

    public void setValueFromName(Direction dir, int value) {
        switch (dir) {
            case WEST -> this.leftPowerOutput = value;
            case EAST -> this.rightPowerOutput = value;
            case NORTH -> this.centerPowerOutput = value;
        }
    }

    @Override
    protected void loadAdditional(CompoundTag tag, HolderLookup.Provider registries) {
        super.loadAdditional(tag, registries);
        leftPowerOutput = tag.getInt("leftPowerOutput");
        centerPowerOutput = tag.getInt("centerPowerOutput");
        rightPowerOutput = tag.getInt("rightPowerOutput");
    }
}
