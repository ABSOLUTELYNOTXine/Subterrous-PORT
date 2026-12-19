package net.hecco.subterrous.platform;

import net.hecco.subterrous.definition.data.note_channel_instrument.NoteChannelInstrument;
import net.hecco.subterrous.definition.client.sound.note_channel.NoteChannelSoundInstance;
import net.hecco.subterrous.platform.services.ClientHelper;
import net.minecraft.client.Minecraft;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.Level;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.api.distmarker.OnlyIn;

import static net.hecco.subterrous.definition.block.entity.NoteChannelBlockEntity.getEffectSequence;

@OnlyIn(Dist.CLIENT)
public class NeoForgeClientHelper implements ClientHelper {
    @Override
    public Object createNoteChannelSoundInstance(Level level, BlockPos pos, float pitch, NoteChannelInstrument instrument) {
        NoteChannelSoundInstance instance = new NoteChannelSoundInstance(level, pos, getEffectSequence(level, pos),
                instrument.sustainSound().value(), pitch,
                instrument.startFade(), instrument.sustainFade(), instrument.releaseFadeAmount());
        Minecraft.getInstance().getSoundManager().queueTickingSound(instance);
        return instance;
    }
}
