package net.hecco.subterrous.item;

import com.mojang.serialization.Codec;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.NbtOps;
import net.minecraft.nbt.Tag;
import net.minecraft.world.item.ItemStack;

import java.util.Optional;

public final class STItemData {
    private STItemData() {
    }

    public static boolean has(ItemStack stack, String key) {
        return stack.hasTag() && stack.getTag().contains(key);
    }

    public static void remove(ItemStack stack, String key) {
        if (stack.hasTag()) {
            stack.getTag().remove(key);
        }
    }

    public static void putString(ItemStack stack, String key, String value) {
        stack.getOrCreateTag().putString(key, value);
    }

    public static String getString(ItemStack stack, String key, String fallback) {
        return stack.hasTag() ? stack.getTag().getString(key) : fallback;
    }

    public static void putInt(ItemStack stack, String key, int value) {
        stack.getOrCreateTag().putInt(key, value);
    }

    public static int getInt(ItemStack stack, String key, int fallback) {
        return stack.hasTag() && stack.getTag().contains(key, Tag.TAG_INT)
                ? stack.getTag().getInt(key)
                : fallback;
    }

    public static void putLong(ItemStack stack, String key, long value) {
        stack.getOrCreateTag().putLong(key, value);
    }

    public static long getLong(ItemStack stack, String key, long fallback) {
        return stack.hasTag() && stack.getTag().contains(key, Tag.TAG_LONG)
                ? stack.getTag().getLong(key)
                : fallback;
    }

    public static <T> Optional<T> get(ItemStack stack, String key, Codec<T> codec) {
        if (!stack.hasTag() || !stack.getTag().contains(key)) {
            return Optional.empty();
        }
        return codec.parse(NbtOps.INSTANCE, stack.getTag().get(key)).result();
    }

    public static <T> void put(ItemStack stack, String key, Codec<T> codec, T value) {
        codec.encodeStart(NbtOps.INSTANCE, value).result().ifPresent(encoded ->
                stack.getOrCreateTag().put(key, encoded)
        );
    }

    public static CompoundTag getOrCreateCompound(ItemStack stack, String key) {
        return stack.getOrCreateTag().getCompound(key);
    }
}
