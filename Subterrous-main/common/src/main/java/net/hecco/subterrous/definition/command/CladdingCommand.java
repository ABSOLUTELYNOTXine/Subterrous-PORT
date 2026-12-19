package net.hecco.subterrous.definition.command;

import com.mojang.brigadier.CommandDispatcher;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import com.mojang.brigadier.exceptions.DynamicCommandExceptionType;
import com.mojang.brigadier.exceptions.SimpleCommandExceptionType;
import net.hecco.subterrous.definition.command.argument.CladdingArgument;
import net.hecco.subterrous.definition.component.ToolCladding;
import net.hecco.subterrous.definition.data.cladding_material.CladdingMaterial;
import net.hecco.subterrous.registry.misc.STComponents;
import net.hecco.subterrous.registry.misc.STTags;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.Commands;
import net.minecraft.commands.arguments.EntityArgument;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;

import java.util.Collection;

public class CladdingCommand {
    private static final DynamicCommandExceptionType ERROR_NOT_LIVING_ENTITY = new DynamicCommandExceptionType((object) -> Component.translatableEscape("commands.cladding.failed.entity", object));
    private static final DynamicCommandExceptionType ERROR_NO_ITEM = new DynamicCommandExceptionType((object) -> Component.translatableEscape("commands.cladding.failed.itemless", object));
    private static final DynamicCommandExceptionType ERROR_INCOMPATIBLE = new DynamicCommandExceptionType((object) -> Component.translatableEscape("commands.cladding.failed.incompatible", object));
    private static final SimpleCommandExceptionType ERROR_NOTHING_HAPPENED = new SimpleCommandExceptionType(Component.translatable("commands.cladding.failed"));

    public static void register(CommandDispatcher<CommandSourceStack> dispatcher) {
        dispatcher.register(Commands.literal("cladding_st").requires((commandSourceStack) -> commandSourceStack.hasPermission(2))
                .then(Commands.argument("targets", EntityArgument.entities())
                    .then(Commands.argument("material", CladdingArgument.cladding())
                        .executes((commandContext) ->
                                clad(
                                        commandContext.getSource(),
                                        EntityArgument.getEntities(commandContext, "targets"),
                                        CladdingArgument.getCladding(commandContext, "material")
                                )
                        )
                    )
                )
        );
    }

    private static int clad(CommandSourceStack source, Collection<? extends Entity> targets, CladdingMaterial material) throws CommandSyntaxException {
        int i = 0;

        for(Entity entity : targets) {
            if (entity instanceof LivingEntity livingEntity) {
                ItemStack itemStack = livingEntity.getMainHandItem();
                if (!itemStack.isEmpty()) {
                    if (itemStack.is(STTags.ItemTags.CLADDABLE_TOOLS) && !itemStack.has(STComponents.TOOL_CLADDING.get())) {
                        itemStack.set(STComponents.TOOL_CLADDING.get(), new ToolCladding(material));
                        i++;
                    } else if (targets.size() == 1) {
                        throw ERROR_INCOMPATIBLE.create(livingEntity.getName().getString());
                    }
                } else if (targets.size() == 1) {
                    throw ERROR_NO_ITEM.create(livingEntity.getName().getString());
                }
            } else if (targets.size() == 1) {
                throw ERROR_NOT_LIVING_ENTITY.create(entity.getName().getString());
            }
        }

        if (i == 0) {
            throw ERROR_NOTHING_HAPPENED.create();
        } else {
            if (targets.size() == 1) {
                source.sendSuccess(() -> Component.translatable("commands.cladding.success.single", material.assetName(), targets.iterator().next().getDisplayName(), ((LivingEntity)targets.iterator().next()).getMainHandItem().getDisplayName()), true);
            } else {
                source.sendSuccess(() -> Component.translatable("commands.cladding.success.multiple", material.assetName(), targets.size()), true);
            }

            return i;
        }
    }
}
