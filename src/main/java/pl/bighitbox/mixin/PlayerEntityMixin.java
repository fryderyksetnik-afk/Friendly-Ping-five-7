package pl.bighitbox.mixin;

import net.minecraft.entity.EntityDimensions;
import net.minecraft.entity.EntityPose;
import net.minecraft.entity.player.PlayerEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(PlayerEntity.class)
public abstract class PlayerEntityMixin {

    // Podczas lotu na elytrze (poza FALL_FLYING) gracz ma normalny hitbox 0.6 x 1.8.
    // Wysokość oczu zostaje oryginalna, żeby kamera działała tak samo jak w vanilli.
    @Inject(method = "getBaseDimensions", at = @At("RETURN"), cancellable = true)
    private void bighitbox$standingHitbox(EntityPose pose, CallbackInfoReturnable<EntityDimensions> cir) {
        if (pose == EntityPose.FALL_FLYING) {
            EntityDimensions original = cir.getReturnValue();
            cir.setReturnValue(PlayerEntity.STANDING_DIMENSIONS.withEyeHeight(original.eyeHeight()));
        }
    }
}
