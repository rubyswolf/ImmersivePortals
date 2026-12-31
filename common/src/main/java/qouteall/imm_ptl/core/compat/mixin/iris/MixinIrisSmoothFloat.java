package qouteall.imm_ptl.core.compat.mixin.iris;

import net.irisshaders.iris.parsing.SmoothFloat;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import qouteall.imm_ptl.core.compat.iris_portal_view.IrisPortalBiome;

@Mixin(value = SmoothFloat.class, remap = false)
public class MixinIrisSmoothFloat {
    @Shadow
    private boolean hasInitialValue;

    @Inject(method = "updateAndGet", at = @At("HEAD"), require = 0)
    private void ip_restartBiomeBlend(float value, float fadeUp, float fadeDown, CallbackInfoReturnable<Float> cir) {
        if (IrisPortalBiome.shouldResetBlend()) hasInitialValue = false;
    }
}
