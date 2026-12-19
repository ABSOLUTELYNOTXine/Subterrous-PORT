package net.hecco.subterrous.definition.block;

import net.hecco.subterrous.definition.client.sound.note_channel.NoteChannelEffect;
import net.hecco.subterrous.registry.content.STBlocks;
import net.hecco.subterrous.registry.misc.STTags;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.RandomSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.ItemInteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.block.state.properties.BooleanProperty;
import net.minecraft.world.level.block.state.properties.DirectionProperty;
import net.minecraft.world.level.block.state.properties.IntegerProperty;
import net.minecraft.world.phys.BlockHitResult;
import org.jetbrains.annotations.Nullable;

public class NoteChannelBlock extends Block {

    public static final BooleanProperty END = BooleanProperty.create("end");
    public static final IntegerProperty FRAME = IntegerProperty.create("frame", 0, 7);
    public static final DirectionProperty FACING = BlockStateProperties.FACING;

    public static final int MAX_LENGTH = 7;

    private final NoteChannelEffect effect;

    public NoteChannelBlock(NoteChannelEffect effect, Properties properties) {
        super(properties);
        this.registerDefaultState(this.getStateDefinition().any().setValue(END, true).setValue(FRAME, 0).setValue(FACING, Direction.UP));
        this.effect = effect;
    }

    public NoteChannelEffect getNoteChannelEffect() {
        return this.effect;
    }

    @Override
    public @Nullable BlockState getStateForPlacement(BlockPlaceContext context) {
        Level level = context.getLevel();
        BlockPos pos = context.getClickedPos();
        Direction direction = context.getClickedFace();
        int lengthBelow = getLengthBelow(level, pos, direction);
        if ((lengthBelow <= 1 || lengthBelow > MAX_LENGTH) && this == STBlocks.NOTE_CHANNEL.get() && !level.getBlockState(getPrevBlockPos(pos, direction)).is(STBlocks.NOTE_CHANNEL_BASE.get())) {
            return STBlocks.NOTE_CHANNEL_BASE.get().defaultBlockState().setValue(FACING, direction);
        }
        if (level.getBlockState(getNextBlockPos(pos, direction)).is(STTags.BlockTags.NOTE_CHANNEL_CHANNEL_BLOCKS) && lengthBelow < MAX_LENGTH) {
            return this.defaultBlockState().setValue(END, false).setValue(FACING, direction);
        } else {
            return this.defaultBlockState().setValue(END, true).setValue(FACING, direction);
        }
    }

    public static BlockPos getNextBlockPos(BlockPos pos, BlockState state) {
        return pos.relative(state.getValue(FACING));
    }

    public static BlockPos getNextBlockPos(BlockPos pos, Direction direction) {
        return pos.relative(direction);
    }

    public static BlockPos getNextBlockPos(BlockPos pos, BlockState state, int i) {
        return pos.relative(state.getValue(FACING), i);
    }

    public static BlockPos getPrevBlockPos(BlockPos pos, BlockState state) {
        return pos.relative(state.getValue(FACING).getOpposite());
    }

    public static BlockPos getPrevBlockPos(BlockPos pos, Direction direction) {
        return pos.relative(direction.getOpposite());
    }

    public static boolean nextBlockIsPartOfChannel(LevelAccessor level, BlockPos pos) {
        BlockState state = level.getBlockState(pos);
        BlockState otherState = level.getBlockState(getNextBlockPos(pos, state));
        return otherState.is(STTags.BlockTags.NOTE_CHANNEL_CHANNEL_BLOCKS) && otherState.getValue(FACING) == state.getValue(FACING);
    }

    @Override
    public ItemStack getCloneItemStack(LevelReader level, BlockPos pos, BlockState state) {
        return STBlocks.NOTE_CHANNEL.get().asItem().getDefaultInstance();
    }

    @Override
    protected ItemInteractionResult useItemOn(ItemStack stack, BlockState state, Level level, BlockPos pos, Player player, InteractionHand hand, BlockHitResult hitResult) {
        if (!player.getItemInHand(hand).is(STBlocks.NOTE_CHANNEL.get().asItem())) {
//            if (this == STBlocks.NOTE_CHANNEL.get()) {
//                return swapNoteChannel(STBlocks.VIBRATO_NOTE_CHANNEL.get().defaultBlockState().setValue(END, state.getValue(END)), level, pos, player);
//            } else if (this == STBlocks.VIBRATO_NOTE_CHANNEL.get()) {
//                return swapNoteChannel(STBlocks.PITCH_SHIFT_UP_NOTE_CHANNEL.get().defaultBlockState().setValue(END, state.getValue(END)), level, pos, player);
//            } else if (this == STBlocks.PITCH_SHIFT_UP_NOTE_CHANNEL.get()) {
//                return swapNoteChannel(STBlocks.PITCH_SHIFT_DOWN_NOTE_CHANNEL.get().defaultBlockState().setValue(END, state.getValue(END)), level, pos, player);
//            } else if (this == STBlocks.PITCH_SHIFT_DOWN_NOTE_CHANNEL.get()) {
//                return swapNoteChannel(STBlocks.NOTE_CHANNEL.get().defaultBlockState().setValue(END, state.getValue(END)), level, pos, player);
//            }
        }
        return super.useItemOn(stack, state, level, pos, player, hand, hitResult);
    }

    private ItemInteractionResult swapNoteChannel(BlockState state, Level level, BlockPos pos, Player player) {
        level.setBlock(pos, state, 2);
        player.displayClientMessage(Component.translatable("block.subterrous.note_channel." + ((NoteChannelBlock) state.getBlock()).getNoteChannelEffect().toString()), true);
        return ItemInteractionResult.SUCCESS;
    }

    @Override
    protected void tick(BlockState state, ServerLevel level, BlockPos pos, RandomSource random) {
        if (state.getValue(FRAME) < 7) {
            level.setBlock(pos, state.cycle(FRAME), Block.UPDATE_ALL);
            level.scheduleTick(pos, this, 2);
            if (state.getValue(FRAME) == 3 && !state.getValue(END) && nextBlockIsPartOfChannel(level, pos)) {
                level.scheduleTick(getNextBlockPos(pos, state), level.getBlockState(getNextBlockPos(pos, state)).getBlock(), 2);
            }
        } else {
            level.setBlock(pos, state.setValue(FRAME, 0), Block.UPDATE_ALL);
        }
        super.tick(state, level, pos, random);
    }

    @Override
    protected BlockState updateShape(BlockState state, Direction direction, BlockState neighborState, LevelAccessor level, BlockPos pos, BlockPos neighborPos) {
        int lengthBelow = getLengthBelow(level, pos);
        if ((lengthBelow <= 1 || lengthBelow > MAX_LENGTH) && state.is(STBlocks.NOTE_CHANNEL.get()) && !level.getBlockState(getPrevBlockPos(pos, state)).is(STBlocks.NOTE_CHANNEL_BASE.get())) {
            return STBlocks.NOTE_CHANNEL_BASE.get().defaultBlockState().setValue(FACING, state.getValue(FACING));
        }
        if (nextBlockIsPartOfChannel(level, pos) && lengthBelow < MAX_LENGTH) {
            return state.setValue(END, false);
        } else {
            return state.setValue(END, true);
        }
    }

    public static int getLengthBelow(LevelAccessor world, BlockPos pos) {
        BlockPos iPos = getPrevBlockPos(pos, world.getBlockState(pos));
        int length = 1;
        for (int i = 1; i < MAX_LENGTH + 1; i++) {
            if (world.getBlockState(iPos).getBlock() instanceof NoteChannelBlock && world.getBlockState(iPos).getValue(FACING) == world.getBlockState(pos).getValue(FACING)) {
                length += 1;
                iPos = getPrevBlockPos(iPos, world.getBlockState(iPos));
            } else {
                break;
            }
        }
        return length;
    }

    public static int getLengthBelow(LevelAccessor world, BlockPos pos, Direction direction) {
        BlockPos iPos = getPrevBlockPos(pos, direction);
        int length = 1;
        for (int i = 1; i < MAX_LENGTH + 1; i++) {
            if (world.getBlockState(iPos).getBlock() instanceof NoteChannelBlock && world.getBlockState(iPos).getValue(FACING) == direction) {
                length += 1;
                iPos = getPrevBlockPos(iPos, world.getBlockState(iPos));
            } else {
                break;
            }
        }
        return length;
    }

    @Override
    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
        builder.add(FACING, END, FRAME);
        super.createBlockStateDefinition(builder);
    }
}
