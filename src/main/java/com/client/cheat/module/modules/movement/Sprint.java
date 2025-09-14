package com.client.cheat.module.modules.movement;

import com.client.cheat.event.EventTarget;
import com.client.cheat.event.events.EventUpdate;
import com.client.cheat.module.Category;
import com.client.cheat.module.Module;
import org.lwjgl.input.Keyboard;

public class Sprint extends Module {
    
    public Sprint() {
        super("Sprint", "Automatically sprints", Keyboard.KEY_NONE, Category.MOVEMENT);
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
            if (mc.thePlayer.moveForward > 0 && !mc.thePlayer.isSneaking() && !mc.thePlayer.isCollidedHorizontally) {
                mc.thePlayer.setSprinting(true);
            }
        }
    }
}