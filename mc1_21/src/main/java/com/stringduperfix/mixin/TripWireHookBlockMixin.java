package com.stringduperfix.mixin;

import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.TripWireHookBlock;
import net.minecraft.world.level.block.state.BlockState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.Slice;

@Mixin(TripWireHookBlock.class)
public abstract class TripWireHookBlockMixin {

    /**
     * Restores pre-1.21.2 tripwire string duplication (MC-59471 / MC-129055) by allowing
     * TripWireHookBlock#calculateState to re-place the cached wire state even if the
     * block at testPos is no longer tripwire or a tripwire hook (e.g. broken by water or shears).
     */
    @Redirect(
        method = "calculateState",
        slice = @Slice(
            from = @At(
                value = "INVOKE",
                target = "Lnet/minecraft/world/level/block/TripWireHookBlock;emitState(Lnet/minecraft/world/level/Level;Lnet/minecraft/core/BlockPos;ZZZZ)V",
                ordinal = 1
            )
        ),
        at = @At(
            value = "INVOKE",
            target = "Lnet/minecraft/world/level/block/state/BlockState;is(Lnet/minecraft/world/level/block/Block;)Z",
            ordinal = 0
        )
    )
    private static boolean stringduperfix$allowReplacingDestroyedTripwire(BlockState instance, Block block) {
        return true;
    }
}
