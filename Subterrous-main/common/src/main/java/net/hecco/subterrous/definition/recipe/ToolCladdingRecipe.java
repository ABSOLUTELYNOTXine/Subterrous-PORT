package net.hecco.subterrous.definition.recipe;

import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.hecco.subterrous.definition.component.ToolCladding;
import net.hecco.subterrous.definition.data.cladding_material.CladdingMaterial;
import net.hecco.subterrous.definition.data.cladding_material.CladdingMaterials;
import net.hecco.subterrous.registry.misc.STComponents;
import net.hecco.subterrous.registry.misc.STRecipes;
import net.minecraft.core.HolderLookup;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.item.crafting.RecipeSerializer;
import net.minecraft.world.item.crafting.SmithingRecipe;
import net.minecraft.world.item.crafting.SmithingRecipeInput;
import net.minecraft.world.level.Level;

import java.util.Optional;

public class ToolCladdingRecipe implements SmithingRecipe {

    public final Ingredient template;
    public final Ingredient base;
    public final Ingredient addition;

    public ToolCladdingRecipe(Ingredient template, Ingredient base, Ingredient addition) {
        this.template = template;
        this.base = base;
        this.addition = addition;
    }

    public ItemStack assemble(SmithingRecipeInput input, HolderLookup.Provider registries) {
        ItemStack itemstack = input.base();
        if (this.base.test(itemstack)) {
            Optional<CladdingMaterial> optional = CladdingMaterials.getFromIngredient(input.addition());
            if (optional.isPresent()) {
                ToolCladding toolCladding = itemstack.get(STComponents.TOOL_CLADDING.get());
                if (toolCladding != null && optional.get().equals(toolCladding.material())) {
                    return ItemStack.EMPTY;
                }

                ItemStack itemstack1 = itemstack.copyWithCount(1);
                itemstack1.set(STComponents.TOOL_CLADDING.get(), new ToolCladding(optional.get()));
                return itemstack1;
            }
        }

        return ItemStack.EMPTY;
    }

    public ItemStack getResultItem(HolderLookup.Provider registries) {
        ItemStack itemStack = new ItemStack(Items.IRON_PICKAXE);

        return itemStack;
    }

    @Override
    public RecipeSerializer<?> getSerializer() {
        return STRecipes.CLADDING_SERIALIZER.get();
    }

    @Override
    public boolean isTemplateIngredient(ItemStack stack) {
        return this.template.test(stack);
    }

    @Override
    public boolean isBaseIngredient(ItemStack stack) {
        return this.base.test(stack);
    }

    @Override
    public boolean isAdditionIngredient(ItemStack stack) {
        return this.addition.test(stack);
    }

    @Override
    public boolean matches(SmithingRecipeInput input, Level level) {
        return this.template.test(input.template()) && this.base.test(input.base()) && this.addition.test(input.addition());
    }

    public static class Serializer implements RecipeSerializer<ToolCladdingRecipe> {
        private static final MapCodec<ToolCladdingRecipe> CODEC = RecordCodecBuilder.mapCodec(
                p_301227_ -> p_301227_.group(
                                Ingredient.CODEC.fieldOf("template").forGetter(p_301070_ -> p_301070_.template),
                                Ingredient.CODEC.fieldOf("base").forGetter(p_300969_ -> p_300969_.base),
                                Ingredient.CODEC.fieldOf("addition").forGetter(p_300977_ -> p_300977_.addition)
                        )
                        .apply(p_301227_, ToolCladdingRecipe::new)
        );
        public static final StreamCodec<RegistryFriendlyByteBuf, ToolCladdingRecipe> STREAM_CODEC = StreamCodec.of(
                ToolCladdingRecipe.Serializer::toNetwork, ToolCladdingRecipe.Serializer::fromNetwork
        );

        @Override
        public MapCodec<ToolCladdingRecipe> codec() {
            return CODEC;
        }

        @Override
        public StreamCodec<RegistryFriendlyByteBuf, ToolCladdingRecipe> streamCodec() {
            return STREAM_CODEC;
        }

        private static ToolCladdingRecipe fromNetwork(RegistryFriendlyByteBuf buffer) {
            Ingredient ingredient = Ingredient.CONTENTS_STREAM_CODEC.decode(buffer);
            Ingredient ingredient1 = Ingredient.CONTENTS_STREAM_CODEC.decode(buffer);
            Ingredient ingredient2 = Ingredient.CONTENTS_STREAM_CODEC.decode(buffer);
            return new ToolCladdingRecipe(ingredient, ingredient1, ingredient2);
        }

        private static void toNetwork(RegistryFriendlyByteBuf buffer, ToolCladdingRecipe recipe) {
            Ingredient.CONTENTS_STREAM_CODEC.encode(buffer, recipe.template);
            Ingredient.CONTENTS_STREAM_CODEC.encode(buffer, recipe.base);
            Ingredient.CONTENTS_STREAM_CODEC.encode(buffer, recipe.addition);
        }
    }
}
