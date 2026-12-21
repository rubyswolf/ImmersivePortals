package qouteall.imm_ptl.core.compat.mixin.iris;

import com.mojang.renderpearl.api.textures.GpuTextureView;
import net.irisshaders.iris.targets.RenderTarget;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Invoker;

// Iris 1.12 exposes these views. Keep compilation compatible with 1.11.
@Mixin(value = RenderTarget.class, remap = false)
public interface IrisRenderTargetAccessor {
    @Invoker("getTextureView")
    GpuTextureView ip_getTextureView(boolean alt, boolean mipmaps);
}
