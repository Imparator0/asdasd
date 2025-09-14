package com.client.cheat.module.modules.movement;

import com.client.cheat.event.EventTarget;
import com.client.cheat.event.events.EventUpdate;
import com.client.cheat.module.Category;
import com.client.cheat.module.Module;
import com.client.cheat.setting.Setting;
import org.lwjgl.input.Keyboard;

public class Fly extends Module {
    
    private Setting speed = new Setting("Speed", 1.0);
    
    public Fly() {
        super("Fly", "Allows you to fly", Keyboard.KEY_F, Category.MOVEMENT);
        addSetting(speed);
    }
    
    @Override
    public void onEnable() {
        
    }
    
    @Override
    public void onDisable() {
        mc.thePlayer.capabilities.isFlying = false;
        mc.thePlayer.capabilities.allowFlying = false;
    }
    
    @EventTarget
    public void onUpdate(EventUpdate event) {
        if (event.getType() == EventUpdate.Type.PRE) {
            mc.thePlayer.capabilities.isFlying = true;
            mc.thePlayer.capabilities.allowFlying = true;
            mc.thePlayer.capabilities.setFlySpeed(((Double) speed.getValue()).floatValue() * 0.1f);
            
            if (mc.gameSettings.keyBindJump.isKeyDown()) {
                mc.thePlayer.motionY += (Double) speed.getValue() * 0.5;
            }
            if (mc.gameSettings.keyBindSneak.isKeyDown()) {
                mc.thePlayer.motionY -= (Double) speed.getValue() * 0.5;
            }
        }
    }
}