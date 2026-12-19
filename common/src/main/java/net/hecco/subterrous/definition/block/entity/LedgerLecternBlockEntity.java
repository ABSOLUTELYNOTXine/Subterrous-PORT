package net.hecco.subterrous.definition.block.entity;

import net.hecco.subterrous.registry.content.STBlockEntities;
import net.hecco.subterrous.registry.misc.STComponents;
import net.minecraft.core.BlockPos;
import net.minecraft.core.HolderLookup;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ClientGamePacketListener;
import net.minecraft.network.protocol.game.ClientboundBlockEntityDataPacket;
import net.minecraft.world.Clearable;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import org.jetbrains.annotations.Nullable;


public class LedgerLecternBlockEntity extends BlockEntity implements Clearable {
    ItemStack book;
    boolean bookPowered = false;
    public LedgerLecternBlockEntity(BlockPos pos, BlockState blockState) {
        super(STBlockEntities.LEDGER_LECTERN.get(), pos, blockState);
        this.book = ItemStack.EMPTY;
    }

    public ItemStack getBook() {
        return this.book;
    }

    public void setBook(ItemStack stack) {
        this.book = stack;
        Boolean bool = book.get(STComponents.PINGING.get());
        if (Boolean.TRUE.equals(bool)) {
            this.bookPowered = bool;
        }
        this.setChanged();
    }

    public void setBookPowered(boolean bookPowered) {
        this.bookPowered = bookPowered;
        this.book.set(STComponents.PINGING.get(), bookPowered);
        this.setChanged();
    }

    public boolean isBookPowered() {
        return this.bookPowered;
    }

    public boolean onlyOpCanSetNbt() {
        return true;
    }

    protected void loadAdditional(CompoundTag tag, HolderLookup.Provider registries) {
        super.loadAdditional(tag, registries);
        if (tag.contains("Book", 10)) {
            this.book = ItemStack.parse(registries, tag.getCompound("Book")).orElse(ItemStack.EMPTY);
        } else {
            this.book = ItemStack.EMPTY;
        }
        if (tag.contains("Powered")) {
            this.bookPowered = tag.getBoolean("Powered");
        }
    }

    protected void saveAdditional(CompoundTag tag, HolderLookup.Provider registries) {
        super.saveAdditional(tag, registries);
        if (!this.getBook().isEmpty()) {
            tag.put("Book", this.getBook().save(registries));
        }
        tag.putBoolean("Powered", this.bookPowered);
    }

    @Override
    public @Nullable Packet<ClientGamePacketListener> getUpdatePacket() {
        return ClientboundBlockEntityDataPacket.create(this);
    }

    @Override
    public CompoundTag getUpdateTag(HolderLookup.Provider registries) {
        CompoundTag tag = super.getUpdateTag(registries);
        if (!this.book.isEmpty()) {
            tag.put("Book", this.book.save(registries));
        }
        tag.putBoolean("Powered", this.bookPowered);
        return tag;
    }

    public void clearContent() {
        this.setBook(ItemStack.EMPTY);
    }
}
