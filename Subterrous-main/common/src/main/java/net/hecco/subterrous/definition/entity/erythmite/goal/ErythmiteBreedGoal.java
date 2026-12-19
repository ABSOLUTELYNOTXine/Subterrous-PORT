package net.hecco.subterrous.definition.entity.erythmite.goal;

import net.hecco.subterrous.definition.entity.erythmite.Erythmite;
import net.minecraft.advancements.CriteriaTriggers;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.stats.Stats;
import net.minecraft.world.entity.ExperienceOrb;
import net.minecraft.world.entity.ai.goal.BreedGoal;
import net.minecraft.world.level.GameRules;

public class ErythmiteBreedGoal extends BreedGoal {
    private final Erythmite erythmite;

    public ErythmiteBreedGoal(Erythmite erythmite, double speedModifier) {
        super(erythmite, speedModifier);
        this.erythmite = erythmite;
    }

    @Override
    public boolean canUse() {
        return super.canUse() && !erythmite.hasEgg() && !erythmite.isBaby() && !erythmite.hasFriendName();
    }

    @Override
    protected void breed() {
        ServerPlayer serverplayer = animal.getLoveCause();
        if (serverplayer == null && partner.getLoveCause() != null) {
            serverplayer = partner.getLoveCause();
        }

        if (serverplayer != null) {
            serverplayer.awardStat(Stats.ANIMALS_BRED);
            CriteriaTriggers.BRED_ANIMALS.trigger(serverplayer, animal, partner, null);
        }

        erythmite.setHasEgg(true);
        animal.setAge(6000);
        partner.setAge(6000);
        animal.resetLove();
        partner.resetLove();

        if (level.getGameRules().getBoolean(GameRules.RULE_DOMOBLOOT)) {
            level.addFreshEntity(new ExperienceOrb(level, animal.getX(), animal.getY(), animal.getZ(), animal.getRandom().nextInt(7) + 1));
        }
    }
}
