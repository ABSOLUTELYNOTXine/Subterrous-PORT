package net.hecco.subterrous.definition.client.sound.redrifted;

import net.hecco.subterrous.registry.content.STEffects;
import net.hecco.subterrous.registry.content.STSounds;
import net.minecraft.client.resources.sounds.AbstractTickableSoundInstance;
import net.minecraft.client.resources.sounds.SoundInstance;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.entity.player.Player;

public class RedriftedSoundInstance extends AbstractTickableSoundInstance {
    private final Player player;
    private int time;
    private boolean fading;

    public RedriftedSoundInstance(Player player) {
        super(STSounds.REDRIFTED.get(), SoundSource.PLAYERS, SoundInstance.createUnseededRandom());
        this.player = player;
        this.looping = true;
        this.delay = 0;
        this.volume = 0.01F;
        this.fading = false;

    }

    @Override
    public void tick() {
        ++this.time;

        if (!this.player.isRemoved()) {
            this.x = (float)this.player.getX();
            this.y = (float)this.player.getY();
            this.z = (float)this.player.getZ();
            if (!fading) {
                this.volume = Math.min(this.volume + 0.01f, 1.5f);
                if (player.hasEffect(STEffects.RED_FEVER)) {
                    if (player.getEffect(STEffects.RED_FEVER).endsWithin(70)) {
                        fading = true;
                    }
                } else {
                    if (time > 20) {
                        fading = true;
                    }
                }
            }
            else {
                this.volume = Math.max(this.volume - 0.02f, 0);
                if (this.volume < 0.01) {
                    this.stop();
                }
            }
        } else {
            this.stop();
        }

    }
}