package net.hecco.subterrous.definition.entity.throwing_pick;

import net.minecraft.core.GlobalPos;

import java.util.Optional;

public interface ThrowingPickValuesAccessor {
    Optional<GlobalPos> getThrowingPickPos();
    void setThrowingPickPos(Optional<GlobalPos> globalPos);
    float getThrowingPickProgress();
    void setThrowingPickProgress(float progress);
}
