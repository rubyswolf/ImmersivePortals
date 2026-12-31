package qouteall.imm_ptl.core.compat.mixin.iris;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import net.irisshaders.iris.uniforms.BiomeUniforms;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Holder;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.biome.Biome;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import qouteall.imm_ptl.core.compat.iris_portal_view.IrisPortalBiome;

@Mixin(value = BiomeUniforms.class, remap = false)
public class MixinIrisBiomeUniforms {
    // Complementary derives its Nether fog from Iris' integer biome uniform.
    @WrapOperation(
        method = "lambda$addBiomeUniforms$0",
        at = @At(value = "INVOKE", target = "Lnet/minecraft/world/level/Level;getBiome(Lnet/minecraft/core/BlockPos;)Lnet/minecraft/core/Holder;"),
        require = 0
    )
    private static Holder<Biome> ip_samplePortalBiome(
        Level level, BlockPos position, Operation<Holder<Biome>> original
    ) {
        Holder<Biome> portalBiome = IrisPortalBiome.get();
        return portalBiome != null ? portalBiome : original.call(level, position);
    }
}
