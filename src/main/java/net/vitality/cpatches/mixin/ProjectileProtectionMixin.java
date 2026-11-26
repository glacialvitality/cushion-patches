package net.vitality.cpatches.mixin;

import net.minecraft.server.level.ServerLevel;
import net.minecraft.tags.DamageTypeTags;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.decoration.ArmorStand;
import net.minecraft.world.entity.decoration.Cushion;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin({ArmorStand.class, Cushion.class})
public abstract class ProjectileProtectionMixin {

	@Inject(method = "hurtServer", at = @At("HEAD"), cancellable = true)
	private void preventProjectileAndLightningDamage(ServerLevel level, DamageSource source, float damage, CallbackInfoReturnable<Boolean> cir) {
		if (source.is(DamageTypeTags.IS_PROJECTILE)) {
			cir.setReturnValue(false);
		}
	}
}