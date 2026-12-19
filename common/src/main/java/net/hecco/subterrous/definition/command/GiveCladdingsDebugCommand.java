package net.hecco.subterrous.definition.command;

import com.mojang.brigadier.CommandDispatcher;
import net.hecco.subterrous.definition.command.argument.CladdingArgument;
import net.hecco.subterrous.definition.component.ToolCladding;
import net.hecco.subterrous.definition.data.cladding_material.CladdingMaterial;
import net.hecco.subterrous.definition.data.cladding_material.CladdingMaterials;
import net.hecco.subterrous.platform.Services;
import net.hecco.subterrous.registry.misc.STComponents;
import net.hecco.subterrous.registry.misc.STTags;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.Commands;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.entity.ChestBlockEntity;
import net.minecraft.world.level.block.entity.SignBlockEntity;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.block.state.properties.ChestType;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class GiveCladdingsDebugCommand {

    public static void register(CommandDispatcher<CommandSourceStack> dispatcher) {
        dispatcher.register(Commands.literal("spawn_tool_claddings").requires((commandSourceStack) -> commandSourceStack.hasPermission(4) && commandSourceStack.isPlayer() && (Services.PLATFORM.isDevelopmentEnvironment() || commandSourceStack.getPlayer().getStringUUID().equals("bc56b2c8-9ef8-4532-b045-00f44804bca4")))
                        .executes((commandContext) ->
                                clad(
                                        commandContext.getSource(),
                                        commandContext.getSource().getPlayerOrException()
                                )
                        )
                .then(Commands.argument("material", CladdingArgument.cladding())
                        .executes((commandContext) ->
                                clad(
                                        commandContext.getSource(),
                                        CladdingArgument.getCladding(commandContext, "material"),
                                        commandContext.getSource().getPlayerOrException()
                                )
                        )
                    )
        );
    }

    private static int clad(CommandSourceStack source, CladdingMaterial material, Player player) {
        List<ItemStack> claddable_items = BuiltInRegistries.ITEM.stream().filter(item -> item.getDefaultInstance().is(STTags.ItemTags.CLADDABLE_TOOLS)).filter(item -> item.isEnabled(source.enabledFeatures())).map(item -> {
            ItemStack stack = item.getDefaultInstance();
            stack.set(STComponents.TOOL_CLADDING.get(), new ToolCladding(material));
            return stack;
        }).toList();
        int index = 0;
        for (int i = 0; i < Math.ceil(claddable_items.size()/27d); i++) {
            source.getLevel().setBlock(player.blockPosition().relative(Direction.WEST, i), Blocks.CHEST.defaultBlockState().setValue(BlockStateProperties.CHEST_TYPE, i % 2 == 1 ? ChestType.LEFT : i == Math.ceil(claddable_items.size()/27d)-1 ? ChestType.SINGLE : ChestType.RIGHT), 3);
            if (source.getLevel().getBlockEntity(player.blockPosition().relative(Direction.WEST, i)) instanceof ChestBlockEntity entity) {
                for (int j = 0; j < entity.getContainerSize(); j++) {
                    entity.setItem(j, claddable_items.get(index));
                    index++;
                    if (index > claddable_items.size()-1) break;
                }
            }
            if (i == 0) {
                source.getLevel().setBlock(player.blockPosition().relative(Direction.NORTH), Blocks.DARK_OAK_WALL_SIGN.defaultBlockState(), 2);
                if (source.getLevel().getBlockEntity(player.blockPosition().relative(Direction.NORTH)) instanceof SignBlockEntity entity) {
                    entity.setText(entity.getText(true).setHasGlowingText(false).setMessage(1, material.description()), true);
                }
            }
        }
        source.sendSuccess(() -> Component.literal("Spawned chest(s) with " + material.assetName() + " cladded tools"), true);
        return 1;
    }

    private static int clad(CommandSourceStack source, Player player) {
        List<Item> items = BuiltInRegistries.ITEM.stream().filter(item -> item.getDefaultInstance().is(STTags.ItemTags.CLADDABLE_TOOLS)).filter(item -> item.isEnabled(source.enabledFeatures())).toList();
        List<ItemStack> cladded_items = new ArrayList<>();
        List<CladdingMaterial> materials = new ArrayList<>(CladdingMaterials.CLADDINGS.values().stream().toList());
        Collections.reverse(materials);
        int offset = 0;
        for (CladdingMaterial material : materials) {
            cladded_items.clear();
            cladded_items.addAll(items.stream().map(item -> {
                ItemStack stack = item.getDefaultInstance();
                stack.set(STComponents.TOOL_CLADDING.get(), new ToolCladding(material));
                return stack;
            }).toList());

            BlockPos startPos = player.blockPosition().relative(Direction.WEST, offset);

            int index = 0;
            for (int i = 0; i < Math.ceil(cladded_items.size() / 27d); i++) {
                source.getLevel().setBlock(startPos.relative(Direction.WEST, i), Blocks.CHEST.defaultBlockState().setValue(BlockStateProperties.CHEST_TYPE, i % 2 == 1 ? ChestType.LEFT : i == Math.ceil(cladded_items.size() / 27d) - 1 ? ChestType.SINGLE : ChestType.RIGHT), 3);
                if (source.getLevel().getBlockEntity(startPos.relative(Direction.WEST, i)) instanceof ChestBlockEntity entity) {
                    for (int j = 0; j < entity.getContainerSize(); j++) {
                        entity.setItem(j, cladded_items.get(index));
                        index++;
                        if (index > cladded_items.size() - 1) break;
                    }
                }
                if (i == 0) {
                    source.getLevel().setBlock(startPos.relative(Direction.NORTH), Blocks.DARK_OAK_WALL_SIGN.defaultBlockState(), 2);
                    if (source.getLevel().getBlockEntity(startPos.relative(Direction.NORTH)) instanceof SignBlockEntity entity) {
                        entity.setText(entity.getText(true).setHasGlowingText(false).setMessage(1, material.description()), true);
                    }
                }
                offset++;
            }
        }
        source.sendSuccess(() -> Component.literal("Spawned chest(s) with all cladded tools"), true);
        return 1;
    }
}
