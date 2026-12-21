package qouteall.imm_ptl.core.compat.mixin.iris;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import net.irisshaders.iris.Iris;
import net.irisshaders.iris.pipeline.CompositeRenderer;
import net.irisshaders.iris.targets.RenderTarget;
import net.irisshaders.iris.targets.RenderTargets;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import qouteall.imm_ptl.core.render.portalview.PortalViewRenderer;

@Mixin(value = CompositeRenderer.class, remap = false)
public abstract class MixinIrisCompositeRenderer {
    @Shadow @Final private RenderTargets renderTargets;

    @WrapOperation(method = "renderAll", require = 0, at = @At(value = "INVOKE",
        target = "Lnet/irisshaders/iris/targets/RenderTarget;generateMipmaps(Z)V"))
    private void ip_beforeBloom(RenderTarget target, boolean alt, Operation<Void> original) {
        if (target == renderTargets.get(0) && (Object) target instanceof IrisRenderTargetAccessor accessor
            && Iris.getCurrentPackName().startsWith("ComplementaryReimagined_r5.10.1")) {
            PortalViewRenderer.beforeBloom(accessor.ip_getTextureView(alt, false));
        }
        original.call(target, alt);
    }
}
