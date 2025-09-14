package com.client.cheat.mixins;

import com.client.cheat.CheatClient;
import com.client.cheat.event.events.EventRender3D;
import net.minecraft.client.renderer.EntityRenderer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(EntityRenderer.class)
public class MixinEntityRenderer {
    
    @Inject(method = "renderWorldPass", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/renderer/RenderGlobal;drawSelectionBox(Lnet/minecraft/entity/player/EntityPlayer;Lnet/minecraft/util/MovingObjectPosition;IF)V"), cancellable = true)
    public void onRender3D(int pass, float partialTicks, long finishTimeNano, CallbackInfo ci) {
        if (CheatClient.eventManager != null) {
            CheatClient.eventManager.call(new EventRender3D(partialTicks));
        }
    }
}