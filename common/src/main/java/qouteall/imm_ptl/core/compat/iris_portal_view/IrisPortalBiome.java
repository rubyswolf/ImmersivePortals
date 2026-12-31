package qouteall.imm_ptl.core.compat.iris_portal_view;

import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Holder;
import net.minecraft.world.level.biome.Biome;
import org.jetbrains.annotations.Nullable;
import qouteall.imm_ptl.core.portal.Portal;

/** The biome sampled just past the exit of the Iris view currently being drawn. */
public final class IrisPortalBiome {
    private record Sample(ClientLevel level, BlockPos position) {}

    private static final ThreadLocal<Sample> current = new ThreadLocal<>();

    private static final ThreadLocal<Boolean> resetBlend = new ThreadLocal<>();

    private IrisPortalBiome() {}

    public static boolean isActive() {
        return current.get() != null;
    }

    public static boolean shouldResetBlend() {
        return Boolean.TRUE.equals(resetBlend.get());
    }

    public static void withResetBlend(Runnable update) {
        Boolean previous = resetBlend.get();
        resetBlend.set(true);
        try {
            update.run();
        }
        finally {
            if (previous == null) resetBlend.remove();
            else resetBlend.set(previous);
        }
    }

    public static Runnable enter(ClientLevel level, Portal portal) {
        Sample previous = current.get();
        // The transformed camera can still be behind the exit plane. Sample the visible side.
        BlockPos exit = BlockPos.containing(portal.getDestPos().add(portal.getContentDirection()));
        current.set(new Sample(level, exit));
        return () -> {
            if (previous == null) current.remove();
            else current.set(previous);
        };
    }

    public static @Nullable Holder<Biome> get() {
        Sample sample = current.get();
        return sample != null && sample.level().hasChunkAt(sample.position())
            ? sample.level().getBiome(sample.position())
            : null;
    }
}
