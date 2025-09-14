package com.client.cheat.module.modules.combat;

import com.client.cheat.event.EventTarget;
import com.client.cheat.event.events.EventUpdate;
import com.client.cheat.module.Category;
import com.client.cheat.module.Module;
import com.client.cheat.setting.Setting;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.monster.EntityMob;
import net.minecraft.entity.passive.EntityAnimal;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.MathHelper;
import org.lwjgl.input.Keyboard;

public class KillAura extends Module {
    
    private Setting range = new Setting("Range", 4.0);
    private Setting players = new Setting("Players", true);
    private Setting mobs = new Setting("Mobs", true);
    private Setting animals = new Setting("Animals", false);
    private Setting aps = new Setting("APS", 10.0);
    
    private long lastAttack = 0;
    
    public KillAura() {
        super("KillAura", "Automatically attacks entities", Keyboard.KEY_R, Category.COMBAT);
        addSetting(range);
        addSetting(players);
        addSetting(mobs);
        addSetting(animals);
        addSetting(aps);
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
            EntityLivingBase target = getClosestEntity();
            
            if (target != null) {
                if (System.currentTimeMillis() - lastAttack >= 1000 / ((Double) aps.getValue()).intValue()) {
                    faceEntity(target);
                    mc.playerController.attackEntity(mc.thePlayer, target);
                    mc.thePlayer.swingItem();
                    lastAttack = System.currentTimeMillis();
                }
            }
        }
    }
    
    private EntityLivingBase getClosestEntity() {
        EntityLivingBase closestEntity = null;
        double closestDistance = Double.MAX_VALUE;
        
        for (Entity entity : mc.theWorld.loadedEntityList) {
            if (entity == mc.thePlayer) continue;
            if (!(entity instanceof EntityLivingBase)) continue;
            
            EntityLivingBase livingBase = (EntityLivingBase) entity;
            
            if (!isValidTarget(livingBase)) continue;
            
            double distance = mc.thePlayer.getDistanceToEntity(entity);
            
            if (distance <= (Double) range.getValue() && distance < closestDistance) {
                closestEntity = livingBase;
                closestDistance = distance;
            }
        }
        
        return closestEntity;
    }
    
    private boolean isValidTarget(EntityLivingBase entity) {
        if (entity.isDead) return false;
        
        if (entity instanceof EntityPlayer && (Boolean) players.getValue()) {
            return entity != mc.thePlayer;
        }
        
        if (entity instanceof EntityMob && (Boolean) mobs.getValue()) {
            return true;
        }
        
        if (entity instanceof EntityAnimal && (Boolean) animals.getValue()) {
            return true;
        }
        
        return false;
    }
    
    private void faceEntity(EntityLivingBase entity) {
        double x = entity.posX - mc.thePlayer.posX;
        double z = entity.posZ - mc.thePlayer.posZ;
        double y = entity.posY + entity.getEyeHeight() - (mc.thePlayer.posY + mc.thePlayer.getEyeHeight());
        
        double dist = MathHelper.sqrt_double(x * x + z * z);
        float yaw = (float) (Math.atan2(z, x) * 180.0D / Math.PI) - 90.0F;
        float pitch = (float) (-(Math.atan2(y, dist) * 180.0D / Math.PI));
        
        mc.thePlayer.rotationYaw = yaw;
        mc.thePlayer.rotationPitch = pitch;
    }
}