package net.hecco.subterrous.definition.client.sound.note_channel;

import net.hecco.subterrous.registry.misc.STDataRegistries;
import net.minecraft.client.resources.sounds.AbstractTickableSoundInstance;
import net.minecraft.client.resources.sounds.SoundInstance;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;

import java.util.ArrayList;
import java.util.concurrent.CopyOnWriteArrayList;

public class NoteChannelSoundInstance extends AbstractTickableSoundInstance {

    private boolean fading;
    private final CopyOnWriteArrayList<NoteChannelEffect> effectSequence;
    private int ticks;
    private final Level level;
    private final boolean sustainFade;
    private final float releaseFadeAmount;
    private final boolean startFade;
    private float noVibratoPitch;

    private static final int length = 12;

    public NoteChannelSoundInstance(Level level, BlockPos pos, ArrayList<NoteChannelEffect> effectSequence, SoundEvent soundEvent, float pitch, boolean startFade, boolean sustainFade, float releaseFadeAmount) {
        super(soundEvent, SoundSource.RECORDS, SoundInstance.createUnseededRandom());
        Vec3 vec = Vec3.atCenterOf(pos);
        this.x = vec.x;
        this.y = vec.y;
        this.z = vec.z;
        this.level = level;
        this.ticks = 0;
        this.fading = false;
        this.looping = true;
        this.effectSequence = new CopyOnWriteArrayList<>(effectSequence);
        this.sustainFade = sustainFade;
        this.startFade = startFade;
        this.releaseFadeAmount = releaseFadeAmount;
        this.volume = startFade ? 0.1f : 5;
        this.pitch = pitch;
        this.noVibratoPitch = pitch;
    }

    public void fadeOut() {
        this.fading = true;
    }

    @Override
    public void tick() {
        ticks++;
        if (startFade) {
            switch (ticks) {
                case 2:
                    volume = 3;
                    break;
                case 3:
                    volume = 5;
                    break;
            }
        }
        if (!fading) {
//            if (ticks % 10 == 0) {
                int i = (ticks+8) / length;
                if (i < this.effectSequence.size()) {
                    NoteChannelEffect effect = this.effectSequence.get(i);
                    if (i > 0 && this.effectSequence.get(Math.max(i-1, 0)) == NoteChannelEffect.VIBRATO) {
                        this.pitch = this.noVibratoPitch;
                    }
                    switch (effect) {
                        case VIBRATO -> {
                            float vibratoDepth = 0.04f;
                            float angle = ((float) (ticks % length) / length) * (float)(Math.PI * 2);
                            this.pitch = this.noVibratoPitch + (float)(Math.sin(angle) * vibratoDepth);
                        }
                        case PITCH_SHIFT_UP -> {
                            this.pitch += 0.059463f/5;
                            this.noVibratoPitch = pitch;
                        }
                        case PITCH_SHIFT_DOWN -> {
                            this.pitch -= 0.059463f/5;
                            this.noVibratoPitch = pitch;
                        }

                    }
                } else {
                    this.fading = true;
                }
//            }
            if (sustainFade) {
                this.volume = Math.max(this.volume - 0.06f, 0);
            }
        } else {
            this.pitch = this.noVibratoPitch;
            this.volume = Math.max(this.volume - (releaseFadeAmount * 3), 0);
        }
        if (this.volume <= 0 && ticks > length/2) {
            stop();
        }
        if (!level.isClientSide() && !isStopped()) {
            for (Player player : level.getEntitiesOfClass(Player.class, new AABB(BlockPos.containing(x, y, z)).inflate(8))) {
                STDataRegistries.CriteriaTriggers.PLAY_NOTE_CHANNEL.get().trigger((ServerPlayer) player, ticks);
            }
        }
    }
}
