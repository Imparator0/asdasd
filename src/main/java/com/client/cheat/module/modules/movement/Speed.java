package com.client.cheat.module.modules.movement;

import com.client.cheat.event.EventTarget;
import com.client.cheat.event.events.EventUpdate;
import com.client.cheat.module.Category;
import com.client.cheat.module.Module;
import com.client.cheat.setting.Setting;
import net.minecraft.util.MathHelper;
import org.lwjgl.input.Keyboard;

public class Speed extends Module {
    
    private Setting speed = new Setting("Speed", 2.0);
    
    public Speed() {
        super("Speed", "Makes you move faster", Keyboard.KEY_V, Category.MOVEMENT);
        addSetting(speed);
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
            if (mc.thePlayer.moveForward != 0 || mc.thePlayer.moveStrafing != 0) {
                if (mc.thePlayer.onGround) {
                    mc.thePlayer.jump();
                }
                
                float yaw = mc.thePlayer.rotationYaw;
                float forward = mc.thePlayer.moveForward;
                float strafe = mc.thePlayer.moveStrafing;
                
                yaw += ((forward < 0.0F) ? 180 : 0) + ((strafe > 0.0F) ? -90.0F * ((forward < 0.0F) ? -0.5F : ((forward > 0.0F) ? 0.5F : 1.0F)) : 0.0F) - ((strafe < 0.0F) ? -90.0F * ((forward < 0.0F) ? -0.5F : ((forward > 0.0F) ? 0.5F : 1.0F)) : 0.0F);
                
                double speedValue = (Double) speed.getValue() * 0.1;
                mc.thePlayer.motionX = MathHelper.cos(yaw * (float)Math.PI / 180.0F) * speedValue;
                mc.thePlayer.motionZ = MathHelper.sin(yaw * (float)Math.PI / 180.0F) * speedValue;
            }
        }
    }
}