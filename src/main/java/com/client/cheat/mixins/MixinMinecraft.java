package com.client.cheat.mixins;

import com.client.cheat.CheatClient;
import com.client.cheat.event.events.EventKey;
import net.minecraft.client.Minecraft;
import org.lwjgl.input.Keyboard;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(Minecraft.class)
public class MixinMinecraft {
    
    @Inject(method = "runTick", at = @At("HEAD"))
    public void onRunTick(CallbackInfo ci) {
        if (Keyboard.next() && Keyboard.getEventKeyState()) {
            if (CheatClient.eventManager != null) {
                CheatClient.eventManager.call(new EventKey(Keyboard.getEventKey()));
            }
        }
    }
}