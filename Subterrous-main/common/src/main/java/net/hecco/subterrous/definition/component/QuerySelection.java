package net.hecco.subterrous.definition.component;

import com.mojang.serialization.Codec;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.world.item.ItemStack;

import java.util.List;

public record QuerySelection(List<ItemStack> stacks) {
    public static final QuerySelection EMPTY = new QuerySelection(List.of());

    public static final Codec<QuerySelection> CODEC = ItemStack.CODEC.listOf().xmap(QuerySelection::new, QuerySelection::stacks);

    public static final StreamCodec<RegistryFriendlyByteBuf, QuerySelection> STREAM_CODEC = ItemStack.LIST_STREAM_CODEC.map(QuerySelection::new, QuerySelection::stacks);

    public QuerySelection(List<ItemStack> stacks) {
        this.stacks = stacks.stream().map(stack -> stack.copyWithCount(1)).toList();
    }

    @Override
    public boolean equals(Object obj) {
        return obj instanceof QuerySelection selection && ItemStack.listMatches(stacks, selection.stacks);
    }

    @Override
    public int hashCode() {
        return ItemStack.hashStackList(stacks);
    }
}
