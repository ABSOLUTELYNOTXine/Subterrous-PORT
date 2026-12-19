package net.hecco.subterrous.definition.command.argument;

import com.mojang.brigadier.StringReader;
import com.mojang.brigadier.arguments.ArgumentType;
import com.mojang.brigadier.context.CommandContext;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import com.mojang.brigadier.exceptions.Dynamic2CommandExceptionType;
import com.mojang.brigadier.suggestion.Suggestions;
import com.mojang.brigadier.suggestion.SuggestionsBuilder;
import net.hecco.subterrous.definition.data.cladding_material.CladdingMaterial;
import net.hecco.subterrous.definition.data.cladding_material.CladdingMaterials;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.SharedSuggestionProvider;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;

import java.util.Optional;
import java.util.concurrent.CompletableFuture;

public class CladdingArgument implements ArgumentType<CladdingMaterial> {

    public static final Dynamic2CommandExceptionType ERROR_UNKNOWN_RESOURCE = new Dynamic2CommandExceptionType((p_304095_, p_304096_) -> Component.translatableEscape("argument.resource.not_found", p_304095_, p_304096_));

    public static CladdingArgument cladding() {
        return new CladdingArgument();
    }

    public static CladdingMaterial  getCladding(CommandContext<CommandSourceStack> commandContext, String cladding) {
        return commandContext.getArgument(cladding, CladdingMaterial.class);
    }


    @Override
    public CladdingMaterial parse(StringReader reader) throws CommandSyntaxException {
        ResourceLocation id = ResourceLocation.read(reader);
        return Optional.ofNullable(CladdingMaterials.CLADDINGS.get(id)).orElseThrow(() -> ERROR_UNKNOWN_RESOURCE.createWithContext(reader, id, id));
    }

    @Override
    public <S> CompletableFuture<Suggestions> listSuggestions(CommandContext<S> context, SuggestionsBuilder builder) {
        return SharedSuggestionProvider.suggest(CladdingMaterials.CLADDINGS.keySet().stream().map(ResourceLocation::toString), builder);
    }
}
