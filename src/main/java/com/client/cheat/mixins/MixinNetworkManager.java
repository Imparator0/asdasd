package com.client.cheat.mixins;

import com.client.cheat.CheatClient;
import com.client.cheat.event.events.EventSendPacket;
import io.netty.channel.ChannelHandlerContext;
import net.minecraft.network.NetworkManager;
import net.minecraft.network.Packet;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(NetworkManager.class)
public class MixinNetworkManager {
    
    @Inject(method = "channelRead0", at = @At("HEAD"), cancellable = true)
    public void onSendPacket(ChannelHandlerContext context, Packet packet, CallbackInfo ci) {
        if (CheatClient.eventManager != null) {
            EventSendPacket event = new EventSendPacket(packet);
            CheatClient.eventManager.call(event);
            
            if (event.isCancelled()) {
                ci.cancel();
            }
        }
    }
}