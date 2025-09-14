package com.client.cheat.mixins;

import com.client.cheat.CheatClient;
import com.client.cheat.event.events.EventRender2D;
import net.minecraft.client.gui.GuiIngame;
import net.minecraft.client.gui.ScaledResolution;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(GuiIngame.class)
public class MixinGuiIngame {
    
    @Inject(method = "renderGameOverlay", at = @At("RETURN"))
    public void onRender2D(float partialTicks, CallbackInfo ci) {
        if (CheatClient.eventManager != null) {
            CheatClient.eventManager.call(new EventRender2D(partialTicks));
        }
    }
}