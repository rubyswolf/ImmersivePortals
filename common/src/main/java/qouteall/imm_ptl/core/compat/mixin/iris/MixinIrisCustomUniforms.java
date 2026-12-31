package qouteall.imm_ptl.core.compat.mixin.iris;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import net.irisshaders.iris.uniforms.custom.CustomUniforms;
import net.irisshaders.iris.uniforms.custom.cached.CachedUniform;
import net.minecraft.client.Minecraft;
import net.minecraft.world.phys.Vec3;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import qouteall.imm_ptl.core.compat.iris_portal_view.IrisPortalBiome;

@Mixin(value = CustomUniforms.class, remap = false)
public class MixinIrisCustomUniforms {
    @Unique
    private Vec3 ip_previousMainCamera;

    @Unique
    private boolean ip_cameraJumped;

    @Inject(method = "update", at = @At("HEAD"), require = 0)
    private void ip_detectCameraJump(CallbackInfo ci) {
        ip_cameraJumped = false;
        if (IrisPortalBiome.isActive()) return;
        Vec3 current = Minecraft.getInstance().gameRenderer.mainCamera().position();
        ip_cameraJumped = ip_previousMainCamera != null && ip_previousMainCamera.distanceToSqr(current) > 16 * 16;
        ip_previousMainCamera = current;
    }

    @WrapOperation(method = "update", require = 0, at = @At(value = "INVOKE",
        target = "Lnet/irisshaders/iris/uniforms/custom/cached/CachedUniform;update()V"))
    private void ip_updateNetherBiomeBlend(CachedUniform uniform, Operation<Void> original) {
        // These are Complementary's selectors for the five Nether fog colours.
        boolean reset = ip_cameraJumped && switch (uniform.getName()) {
            case "inNetherWastes", "inCrimsonForest", "inWarpedForest", "inBasaltDeltas", "inSoulValley" -> true;
            default -> false;
        };
        if (!reset) {
            original.call(uniform);
            return;
        }
        IrisPortalBiome.withResetBlend(() -> original.call(uniform));
    }
}
