package com.client.cheat.mixins;

import com.client.cheat.CheatClient;
import com.client.cheat.event.events.EventUpdate;
import net.minecraft.client.entity.EntityPlayerSP;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(EntityPlayerSP.class)
public class MixinEntityPlayerSP {
    
    @Inject(method = "onUpdate", at = @At("HEAD"))
    public void onUpdatePre(CallbackInfo ci) {
        if (CheatClient.eventManager != null) {
            CheatClient.eventManager.call(new EventUpdate(EventUpdate.Type.PRE));
        }
    }
    
    @Inject(method = "onUpdate", at = @At("RETURN"))
    public void onUpdatePost(CallbackInfo ci) {
        if (CheatClient.eventManager != null) {
            CheatClient.eventManager.call(new EventUpdate(EventUpdate.Type.POST));
        }
    }
}