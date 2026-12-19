package net.hecco.subterrous.mixin.redrift;

import com.mojang.authlib.GameProfile;
import net.hecco.subterrous.definition.client.gui.screen.ledger.PlayerLedgerSlotHightlightAccessor;
import net.hecco.subterrous.definition.client.sound.redrifted.RedriftedSoundInstance;
import net.hecco.subterrous.registry.content.STEffects;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.player.AbstractClientPlayer;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.world.item.ItemStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import java.util.List;

@Mixin(LocalPlayer.class)
public abstract class LocalPlayerMixin extends AbstractClientPlayer implements PlayerLedgerSlotHightlightAccessor {
    public LocalPlayerMixin(ClientLevel clientLevel, GameProfile gameProfile) {
        super(clientLevel, gameProfile);
    }

    @Unique
    private boolean subterrous$playingRedrifted = false;

    @Unique
    private int subterrous$highlightStackTime = 0;

    @Inject(method = "tick", at = @At("TAIL"))
    private void subterrous$tickRedriftedSound(CallbackInfo ci) {
        if (hasEffect(STEffects.RED_FEVER) && !subterrous$playingRedrifted) {
            Minecraft.getInstance().getSoundManager().play(new RedriftedSoundInstance(this));
            subterrous$playingRedrifted = true;
        }
        if (!hasEffect(STEffects.RED_FEVER) && subterrous$playingRedrifted) {
            subterrous$playingRedrifted = false;
        }
        if (subterrous$highlightStackTime > 0) subterrous$highlightStackTime--;
        if (subterrous$highlightStackTime == 0 && !subterrous$highlightedStack.isEmpty()) {
            subterrous$highlightedStack = List.of();
        }
    }

    @Unique
    private List<ItemStack> subterrous$highlightedStack = List.of();

    @Override
    public List<ItemStack> subterrous$getHighlightedStacks() {
        return subterrous$highlightedStack;
    }

    @Override
    public void subterrous$setHighlightedStacks(List<ItemStack> stack) {
        this.subterrous$highlightedStack = stack.stream().map(ItemStack::copy).toList();
        this.subterrous$highlightStackTime = 20 * 30;
    }
}
