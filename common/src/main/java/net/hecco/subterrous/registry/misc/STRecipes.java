package net.hecco.subterrous.registry.misc;

import net.hecco.nexuslib.platform.NLServices;
import net.hecco.subterrous.Subterrous;
import net.hecco.subterrous.definition.recipe.ToolCladdingRecipe;
import net.minecraft.world.item.crafting.Recipe;
import net.minecraft.world.item.crafting.RecipeSerializer;

import java.util.function.Supplier;

public class STRecipes {
//    public static final Supplier<RecipeType<ToolCladdingRecipe>> CLADDING = register("tool_cladding");
//
//    public static <T extends Recipe<?>> Supplier<RecipeType<T>> register(String id) {
//        return NLServices.REGISTRY.registerRecipeType(Subterrous.MOD_ID, id);
//    }

    public static final Supplier<RecipeSerializer<ToolCladdingRecipe>> CLADDING_SERIALIZER = registerSerializer("cladding",
            new ToolCladdingRecipe.Serializer());

    @SuppressWarnings("unchecked")
    public static <T extends Recipe<?>> Supplier<RecipeSerializer<T>> registerSerializer(String id, RecipeSerializer<?> serializer) {
        return NLServices.REGISTRY.registerRecipeSerializer(Subterrous.MOD_ID, id, (RecipeSerializer<T>) serializer);
    }

    public static void register() {
    }
}
