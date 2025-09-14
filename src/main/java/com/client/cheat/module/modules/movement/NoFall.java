package com.client.cheat.module.modules.movement;

import com.client.cheat.event.EventTarget;
import com.client.cheat.event.events.EventUpdate;
import com.client.cheat.module.Category;
import com.client.cheat.module.Module;
import net.minecraft.network.play.client.C03PacketPlayer;
import org.lwjgl.input.Keyboard;

public class NoFall extends Module {
    
    public NoFall() {
        super("NoFall", "Prevents fall damage", Keyboard.KEY_NONE, Category.MOVEMENT);
    }
    
    @Override
    public void onEnable() {
        
    }
    
    @Override
    public void onDisable() {
        
    }
    
    @EventTarget
    public void onUpdate(EventUpdate event) {
        if (event.getType() == EventUpdate.Type.PRE) {
            if (mc.thePlayer.fallDistance > 2.0F) {
                mc.thePlayer.sendQueue.addToSendQueue(new C03PacketPlayer(true));
                mc.thePlayer.fallDistance = 0.0F;
            }
        }
    }
}