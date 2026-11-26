package net.vitality.cpatches.mixin;

import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.LightningBolt;
import net.minecraft.world.entity.decoration.Cushion;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(Cushion.class)
public abstract class CushionLightningMixin {

    @Inject(method = "thunderHit", at = @At("HEAD"), cancellable = true)
    private void cpatches$ignoreLightning(ServerLevel level, LightningBolt lightningBolt, CallbackInfo ci) {
        ci.cancel();
    }
}
