package net.hecco.subterrous.registry.misc;

import com.mojang.serialization.Codec;
import net.hecco.nexuslib.platform.NLServices;
import net.hecco.subterrous.Subterrous;
import net.hecco.subterrous.definition.component.QuerySelection;
import net.hecco.subterrous.definition.component.ToolCladding;
import net.hecco.subterrous.definition.component.TransponderTracker;
import net.minecraft.core.component.DataComponentType;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.ComponentSerialization;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.util.ExtraCodecs;

import java.util.function.Supplier;
import java.util.function.UnaryOperator;

public class STComponents {
    public static final Supplier<DataComponentType<ToolCladding>> TOOL_CLADDING = registerComponent("tool_cladding", (builder) -> builder.persistent(ToolCladding.CODEC).networkSynchronized(ToolCladding.STREAM_CODEC).cacheEncoding());
    public static final Supplier<DataComponentType<String>> TRANSPONDER_FREQUENCY = registerComponent("transponder_frequency", (builder) -> builder.persistent(Codec.STRING).networkSynchronized(ByteBufCodecs.STRING_UTF8).cacheEncoding());
    public static final Supplier<DataComponentType<TransponderTracker>> TRANSPONDER_TRACKER = registerComponent("transponder_tracker", (builder) -> builder.persistent(TransponderTracker.CODEC).networkSynchronized(TransponderTracker.STREAM_CODEC).cacheEncoding());
    public static final Supplier<DataComponentType<String>> LINKED_ENTITY = registerComponent("linked_entity", (builder) -> builder.persistent(Codec.STRING).networkSynchronized(ByteBufCodecs.STRING_UTF8).cacheEncoding());
    public static final Supplier<DataComponentType<Component>> LINKED_ENTITY_INFO = registerComponent("linked_entity_info", (builder) -> builder.persistent(ComponentSerialization.FLAT_CODEC).networkSynchronized(ComponentSerialization.STREAM_CODEC).cacheEncoding());
    public static final Supplier<DataComponentType<Component>> LINKED_COMPASS_INFO = registerComponent("linked_compass_info", (builder) -> builder.persistent(ComponentSerialization.FLAT_CODEC).networkSynchronized(ComponentSerialization.STREAM_CODEC).cacheEncoding());
    public static final Supplier<DataComponentType<Integer>> SUN_CHARGE = registerComponent("sun_charge", (builder) -> builder.persistent(ExtraCodecs.NON_NEGATIVE_INT).networkSynchronized(ByteBufCodecs.VAR_INT));
    public static final Supplier<DataComponentType<Long>> START_TIME = registerComponent("start_time", (builder) -> builder.persistent(Codec.LONG).networkSynchronized(ByteBufCodecs.VAR_LONG));
    public static final Supplier<DataComponentType<Long>> FINISH_TIME = registerComponent("finish_time", (builder) -> builder.persistent(Codec.LONG).networkSynchronized(ByteBufCodecs.VAR_LONG));
    public static final Supplier<DataComponentType<Boolean>> PINGING = registerComponent("pinging", (builder) -> builder.persistent(Codec.BOOL).networkSynchronized(ByteBufCodecs.BOOL));
    public static final Supplier<DataComponentType<QuerySelection>> QUERY_SELECTION = registerComponent("query_selection", (builder) -> builder.persistent(QuerySelection.CODEC).networkSynchronized(QuerySelection.STREAM_CODEC).cacheEncoding());

    private static <T> Supplier<DataComponentType<T>> registerComponent(String name, UnaryOperator<DataComponentType.Builder<T>> builder) {
        return NLServices.REGISTRY.registerComponentType(Subterrous.MOD_ID, name, builder);
    }

    public static void register() {

    }
}
