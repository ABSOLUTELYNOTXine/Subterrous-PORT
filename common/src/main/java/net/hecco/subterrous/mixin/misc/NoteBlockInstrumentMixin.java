package net.hecco.subterrous.mixin.misc;

import net.hecco.subterrous.definition.util.STNoteBlockInstruments;
import net.hecco.subterrous.registry.content.STSounds;
import net.minecraft.core.Holder;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.world.level.block.state.properties.NoteBlockInstrument;
import org.spongepowered.asm.mixin.*;
import org.spongepowered.asm.mixin.gen.Invoker;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import java.util.ArrayList;
import java.util.Arrays;

@Debug(export = true)
@Mixin(NoteBlockInstrument.class)
public abstract class NoteBlockInstrumentMixin {
    @SuppressWarnings("InvokerTarget")
    @Invoker("<init>")
    private static NoteBlockInstrument newNoteType(String internalName, int ordinal, String name, Holder<SoundEvent> sound, NoteBlockInstrument.Type type) {
        throw new AssertionError();
    }

    @SuppressWarnings("ShadowTarget")
    @Shadow
    private static @Final

    @Mutable
    NoteBlockInstrument[] $VALUES;

    @Inject(method = "<clinit>", at = @At(value = "FIELD", opcode = 179, target = "Lnet/minecraft/world/level/block/state/properties/NoteBlockInstrument;$VALUES:[Lnet/minecraft/world/level/block/state/properties/NoteBlockInstrument;", shift = At.Shift.AFTER))
    private static void customNoteBlockSFX(CallbackInfo ci) {
        var notesounds = new ArrayList<>(Arrays.asList($VALUES));
        var last = notesounds.get(notesounds.size() - 1);
        var i = 1;

//        var st_miasmer = newNoteType(
//                "SUBTERROUS_MIASMER",
//                last.ordinal() + i,
//                "subterrous_miasmer",
//                STSounds.NOTE_BLOCK_MIASMER,
//                NoteBlockInstrument.Type.BASE_BLOCK
//        );
//        STNoteBlockInstruments.MIASMER = st_miasmer;
//        notesounds.add(st_miasmer);
//        i++;

        $VALUES = notesounds.toArray(new NoteBlockInstrument[0]);
    }
}