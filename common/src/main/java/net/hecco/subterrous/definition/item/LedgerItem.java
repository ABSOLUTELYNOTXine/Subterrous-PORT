package net.hecco.subterrous.definition.item;

import net.hecco.nexuslib.platform.NLServices;
import net.hecco.subterrous.Subterrous;
import net.hecco.subterrous.definition.block.InventoryNodeBlock;
import net.hecco.subterrous.definition.block.entity.LedgerLecternBlockEntity;
import net.hecco.subterrous.definition.client.gui.screen.ledger.PlayerLedgerSlotHightlightAccessor;
import net.hecco.subterrous.definition.component.QuerySelection;
import net.hecco.subterrous.definition.networking.s2c.OpenLedgerDataPayload;
import net.hecco.subterrous.platform.Services;
import net.hecco.subterrous.registry.content.STBlocks;
import net.hecco.subterrous.registry.content.STSounds;
import net.hecco.subterrous.registry.misc.STComponents;
import net.hecco.subterrous.registry.misc.STDataRegistries;
import net.hecco.subterrous.registry.misc.STTags;
import net.minecraft.client.Minecraft;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.GlobalPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundSource;
import net.minecraft.stats.Stats;
import net.minecraft.world.Container;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.entity.ai.village.poi.PoiManager;
import net.minecraft.world.entity.ai.village.poi.PoiRecord;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.HorizontalDirectionalBlock;
import net.minecraft.world.level.block.LecternBlock;
import net.minecraft.world.level.block.entity.CampfireBlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.AttachFace;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.block.state.properties.ChestType;
import net.minecraft.world.level.gameevent.GameEvent;
import net.minecraft.world.phys.Vec3;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import oshi.util.tuples.Pair;
import oshi.util.tuples.Triplet;

import java.util.*;
import java.util.function.IntSupplier;

public class LedgerItem extends Item {
    public static final IntSupplier LEDGER_NODE_QUERY_LIMIT = () -> Services.CONFIG.getIntConfigValue("ledgerNodeQueryLimit");
    private final String color;
    public LedgerItem(Properties properties, String color) {
        super(properties.component(STComponents.PINGING.get(), false));
        this.color = color;
    }

    public String getColor() {
        return this.color;
    }

    public InteractionResultHolder<ItemStack> use(Level level, Player player, InteractionHand usedHand) {
        ItemStack itemStack = player.getItemInHand(usedHand);
        if (player.isCrouching() && Boolean.TRUE.equals(itemStack.get(STComponents.PINGING.get()))) {
            itemStack.set(STComponents.PINGING.get(), false);
            itemStack.remove(STComponents.QUERY_SELECTION.get());
            if (level.isClientSide()) {
                if (Minecraft.getInstance().player != null && Minecraft.getInstance().player instanceof PlayerLedgerSlotHightlightAccessor data) {
                    data.subterrous$setHighlightedStacks(List.of());
                }
            }
            disableAllNodes(itemStack, player);
        } else {
            pingAndOpen(level, player, itemStack, Optional.empty());
        }
        player.awardStat(Stats.ITEM_USED.get(this));
        return InteractionResultHolder.sidedSuccess(itemStack, level.isClientSide());
    }
    
    public static void pingAndOpen(Level level, Player player, ItemStack itemStack, Optional<GlobalPos> lecternPos) {
        if (level instanceof ServerLevel serverLevel) {

            //Gets all nearby inventory nodes, filters to only ones that match this color ledger
            ArrayList<PoiRecord> nodes = getNodes(player, itemStack, serverLevel);

            Map<ItemStack, Integer> stacks = new HashMap<>();
            List<Block> containerBlocks = new ArrayList<>();

            //Sorts based on distance, closest first
            nodes.sort((i, j) -> {
                double first = player.distanceToSqr(new Vec3(i.getPos().getX(), i.getPos().getY(), i.getPos().getZ()));
                double second = player.distanceToSqr(new Vec3(j.getPos().getX(), j.getPos().getY(), j.getPos().getZ()));
                return Double.compare(first, second);
            });
            //Limits to the first x found, for performances sake
            nodes = new ArrayList<>(nodes.stream().limit(LEDGER_NODE_QUERY_LIMIT.getAsInt()).toList());
            //Used to ensure two nodes dont read the same block
            List<BlockPos> usedPoses = List.of();
            if (!nodes.isEmpty()) {
                for (PoiRecord poi : nodes) {
                    Triplet<List<ItemStack>, Block, List<BlockPos>> data = tryGetContainerInventory(poi.getPos(), serverLevel, usedPoses);
                    usedPoses = data.getC();
                    if (data.getB() != null) {
                        //Keeps track of what blocks it reads from
                        containerBlocks.add(data.getB());
                    }
                    for (ItemStack stack : data.getA()) {
                        //Adds itemstacks from this node to the total count, if an item already exists it adds to the existing count
                        boolean stacked = false;
                        for (Map.Entry<ItemStack, Integer> entry : stacks.entrySet()) {
                            if (ItemStack.isSameItemSameComponents(entry.getKey(), stack)) {
                                entry.setValue(entry.getValue() + stack.getCount());
                                stacked = true;
                            }
                        }
                        if (!stacked) {
                            stacks.put(stack.copy(), stack.getCount());
                        }
                    }
                }
            }
            //Sends data to the client, which also opens the screen
            STDataRegistries.CriteriaTriggers.LEDGER.get().trigger((ServerPlayer) player, itemStack, stacks.size(), containerBlocks.size());
            NLServices.NETWORK.sendToPlayer((ServerPlayer) player, new OpenLedgerDataPayload(itemStack, stacks.entrySet().stream().map((entry) -> new Pair<>(entry.getKey(), entry.getValue())).toList(), containerBlocks, lecternPos));
        }
    }

    private static @NotNull ArrayList<PoiRecord> getNodes(Player player, ItemStack itemStack, ServerLevel serverLevel) {
        return new ArrayList<>(serverLevel.getPoiManager().getInSquare(holder -> holder.is(STTags.PoITags.INVENTORY_NODES), player.blockPosition(), Services.CONFIG.getIntConfigValue("ledgerNodeQueryRadius"), PoiManager.Occupancy.ANY).filter(poi -> isNodeCorrectColor(serverLevel.getBlockState(poi.getPos()), itemStack)).toList());
    }

    private static boolean isNodeCorrectColor(BlockState state, ItemStack ledger) {
        if (state.getBlock() instanceof InventoryNodeBlock node) {
            return node.getColor().equals(((LedgerItem) ledger.getItem()).getColor());
        }
        return false;
    }

    private static Triplet<List<ItemStack>, Block, List<BlockPos>> tryGetContainerInventory(BlockPos pos, ServerLevel level, List<BlockPos> poses) {
        BlockState state = level.getBlockState(pos);
        Direction dir;
        if (state.getValue(InventoryNodeBlock.FACE) == AttachFace.FLOOR) {
            dir = Direction.DOWN;
        } else if (state.getValue(InventoryNodeBlock.FACE) == AttachFace.WALL) {
            dir = state.getValue(InventoryNodeBlock.FACING).getOpposite();
        } else {
            dir = Direction.UP;
        }
        if (poses.contains(pos.relative(dir))) {
            //Returns nothing if there already was a node that read this container
            return new Triplet<>(List.of(), null, poses);
        }
        List<BlockPos> newPoses = new ArrayList<>(poses);
        //gets the container its on
        BlockPos containerPos = pos.relative(dir);
        BlockState containerState = level.getBlockState(containerPos);

        Triplet<List<ItemStack>, Block, List<BlockPos>> unique = tryGetUniqueContainerContents(level, containerState, containerPos, newPoses);
        if (unique != null) return unique;

        if (!containerState.is(STTags.BlockTags.INVENTORY_NODE_BLACKLIST) && level.getBlockEntity(containerPos) instanceof Container container) {
            List<ItemStack> inventory = new ArrayList<>();
            for (int i = 0; i < container.getContainerSize(); i++) {
                if (!container.getItem(i).isEmpty()) {
                    //gets every item in the container
                    inventory.add(container.getItem(i));
                }
            }

            newPoses.add(containerPos);

            //For handling double chest like blocks
            if (containerState.hasProperty(BlockStateProperties.CHEST_TYPE) && containerState.getValue(BlockStateProperties.CHEST_TYPE) != ChestType.SINGLE) {
                ChestType type = containerState.getValue(BlockStateProperties.CHEST_TYPE);
                Direction facing = Direction.NORTH;
                if (containerState.hasProperty(HorizontalDirectionalBlock.FACING)) {
                    facing = containerState.getValue(HorizontalDirectionalBlock.FACING);
                }
                Direction direction = type == ChestType.LEFT
                        ? facing.getClockWise()
                        : facing.getCounterClockWise();

                //Gets and adds the container of the other half of the chest if it is double
                if (level.getBlockEntity(containerPos.relative(direction)) instanceof Container container1) {
                    for (int i = 0; i < container1.getContainerSize(); i++) {
                        if (!container1.getItem(i).isEmpty()) {
                            inventory.add(container1.getItem(i));
                        }
                    }
                }

                //Also disables checking of the other side of the double chest
                newPoses.add(containerPos.relative(direction));
            }
            return new Triplet<>(inventory, containerState.getBlock(), newPoses);
        }
        return new Triplet<>(List.of(), null, poses);
    }

    private static @Nullable Triplet<List<ItemStack>, Block, List<BlockPos>> tryGetUniqueContainerContents(ServerLevel level, BlockState containerState, BlockPos containerPos, List<BlockPos> newPoses) {
        //CAMPFIRES
        if (!containerState.is(STTags.BlockTags.INVENTORY_NODE_BLACKLIST) && level.getBlockEntity(containerPos) instanceof CampfireBlockEntity container) {
            List<ItemStack> inventory = new ArrayList<>();
            for (ItemStack stack : container.getItems()) {
                if (!stack.isEmpty()) inventory.add(stack);
            }
            return new Triplet<>(inventory, containerState.getBlock(), newPoses);
        }
        return null;
    }


    public static void pingRelevantNodes(ItemStack ledger, List<ItemStack> targetStacks, ServerPlayer player, Optional<GlobalPos> lecternPos) {
        if (!targetStacks.isEmpty()) {
            ServerLevel level = (ServerLevel) player.level();
            ArrayList<PoiRecord> nodes = getNodes(player, ledger, level);
            nodes.sort((i, j) -> {
                double first = player.distanceToSqr(new Vec3(i.getPos().getX(), i.getPos().getY(), i.getPos().getZ()));
                double second = player.distanceToSqr(new Vec3(j.getPos().getX(), j.getPos().getY(), j.getPos().getZ()));
                return Double.compare(first, second);
            });
            nodes = new ArrayList<>(nodes.stream().limit(LEDGER_NODE_QUERY_LIMIT.getAsInt()).toList());
            if (!nodes.isEmpty()) {
                for (PoiRecord poi : nodes) {
                    boolean shouldPing = false;
                    Triplet<List<ItemStack>, Block, List<BlockPos>> data = tryGetContainerInventory(poi.getPos(), level, List.of());
                    for (ItemStack stack : data.getA()) {
                        if (targetStacks.stream().anyMatch(stack2 -> ItemStack.isSameItemSameComponents(stack, stack2))) {
                            shouldPing = true;
                            break;
                        }
                    }
                    if (shouldPing) {
                        level.setBlockAndUpdate(poi.getPos(), level.getBlockState(poi.getPos()).setValue(BlockStateProperties.POWERED, true));
                        level.playSeededSound(null, poi.getPos().getX(), poi.getPos().getY(), poi.getPos().getZ(), STSounds.INVENTORY_NODE_PING.get(), SoundSource.BLOCKS, 1.0f, 0.6f + level.random.nextFloat(), 0);
                        level.gameEvent(player, GameEvent.BLOCK_ACTIVATE, poi.getPos());
                    }
                }
            }
            if (lecternPos.isEmpty() && player.getItemInHand(player.swingingArm).is(ledger.getItem())) {
                player.getItemInHand(player.swingingArm).set(STComponents.PINGING.get(), true);
                player.getItemInHand(player.swingingArm).set(STComponents.QUERY_SELECTION.get(), new QuerySelection(targetStacks));
            }
            if (lecternPos.isPresent()) {
                Level lecternLevel = player.server.getLevel(lecternPos.get().dimension());
                if (lecternLevel != null && lecternLevel.getBlockEntity(lecternPos.get().pos()) instanceof LedgerLecternBlockEntity entity) {
                    entity.setBookPowered(true);
                    entity.getBook().set(STComponents.QUERY_SELECTION.get(), new QuerySelection(targetStacks));
                }
            }
        } else {
            if (lecternPos.isPresent()) {
                Level lecternLevel = player.server.getLevel(lecternPos.get().dimension());
                if (lecternLevel != null && lecternLevel.getBlockState(lecternPos.get().pos()).is(STBlocks.LEDGER_LECTERN.get()) && lecternLevel.getBlockEntity(lecternPos.get().pos()) instanceof LedgerLecternBlockEntity entity) {
                    ItemStack stack = entity.getBook();
                    entity.setBook(ItemStack.EMPTY);
                    if (!player.getInventory().add(stack)) {
                        player.drop(stack, false);
                    }
                    BlockState state = lecternLevel.getBlockState(lecternPos.get().pos());
                    lecternLevel.setBlock(lecternPos.get().pos(), Blocks.LECTERN.defaultBlockState().setValue(LecternBlock.FACING, state.getValue(LecternBlock.FACING)).setValue(LecternBlock.POWERED, state.getValue(LecternBlock.POWERED)), 2);
                }
            }
        }
    }

    public static void disableAllNodes(ItemStack ledger, Player player) {
        if (!player.level().isClientSide()) {
            ItemStack itemStack = ItemStack.EMPTY;
            if (player.getItemInHand(InteractionHand.MAIN_HAND).has(STComponents.PINGING.get())) {
                itemStack = player.getItemInHand(InteractionHand.MAIN_HAND);
            } else if (player.getItemInHand(InteractionHand.OFF_HAND).has(STComponents.PINGING.get())) {
                itemStack = player.getItemInHand(InteractionHand.OFF_HAND);
            }
            itemStack.set(STComponents.PINGING.get(), false);
            itemStack.remove(STComponents.QUERY_SELECTION.get());
            ServerLevel level = (ServerLevel) player.level();
            ArrayList<PoiRecord> nodes = getNodes(player, ledger, level);
            nodes.sort((i, j) -> {
                double first = player.distanceToSqr(new Vec3(i.getPos().getX(), i.getPos().getY(), i.getPos().getZ()));
                double second = player.distanceToSqr(new Vec3(j.getPos().getX(), j.getPos().getY(), j.getPos().getZ()));
                return Double.compare(first, second);
            });
            nodes = new ArrayList<>(nodes.stream().limit(LEDGER_NODE_QUERY_LIMIT.getAsInt()).toList());
            if (!nodes.isEmpty()) {
                for (PoiRecord poi : nodes) {
                    level.setBlockAndUpdate(poi.getPos(), level.getBlockState(poi.getPos()).setValue(BlockStateProperties.POWERED, false));
                    level.playSeededSound(null, poi.getPos().getX(), poi.getPos().getY(), poi.getPos().getZ(), STSounds.INVENTORY_NODE_PING.get(), SoundSource.BLOCKS, 0.2f, 0.3f + level.random.nextFloat()/3, 0);
                    level.gameEvent(player, GameEvent.BLOCK_ACTIVATE, poi.getPos());
                }
            }
        }
    }
}
