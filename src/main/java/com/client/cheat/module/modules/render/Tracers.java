package com.client.cheat.module.modules.render;

import com.client.cheat.event.EventTarget;
import com.client.cheat.event.events.EventRender3D;
import com.client.cheat.module.Category;
import com.client.cheat.module.Module;
import com.client.cheat.setting.Setting;
import com.client.cheat.utils.RenderUtils;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.monster.EntityMob;
import net.minecraft.entity.passive.EntityAnimal;
import net.minecraft.entity.player.EntityPlayer;
import org.lwjgl.input.Keyboard;

public class Tracers extends Module {
    
    private Setting players = new Setting("Players", true);
    private Setting mobs = new Setting("Mobs", true);
    private Setting animals = new Setting("Animals", false);
    
    public Tracers() {
        super("Tracers", "Draws lines to entities", Keyboard.KEY_NONE, Category.RENDER);
        addSetting(players);
        addSetting(mobs);
        addSetting(animals);
    }
    
    @Override
    public void onEnable() {
        
    }
    
    @Override
    public void onDisable() {
        
    }
    
    @EventTarget
    public void onRender3D(EventRender3D event) {
        for (Entity entity : mc.theWorld.loadedEntityList) {
            if (entity == mc.thePlayer) continue;
            if (!(entity instanceof EntityLivingBase)) continue;
            
            EntityLivingBase livingBase = (EntityLivingBase) entity;
            
            if (!isValidTarget(livingBase)) continue;
            
            double x = entity.lastTickPosX + (entity.posX - entity.lastTickPosX) * event.getPartialTicks() - mc.getRenderManager().viewerPosX;
            double y = entity.lastTickPosY + (entity.posY - entity.lastTickPosY) * event.getPartialTicks() - mc.getRenderManager().viewerPosY;
            double z = entity.lastTickPosZ + (entity.posZ - entity.lastTickPosZ) * event.getPartialTicks() - mc.getRenderManager().viewerPosZ;
            
            float[] color = getEntityColor(livingBase);
            RenderUtils.drawLine(0, 0, 0, x, y + entity.height / 2, z, color[0], color[1], color[2], 1.0f);
        }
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
    
    private float[] getEntityColor(EntityLivingBase entity) {
        if (entity instanceof EntityPlayer) {
            return new float[]{1.0f, 0.0f, 0.0f}; // Red for players
        } else if (entity instanceof EntityMob) {
            return new float[]{1.0f, 0.5f, 0.0f}; // Orange for mobs
        } else if (entity instanceof EntityAnimal) {
            return new float[]{0.0f, 1.0f, 0.0f}; // Green for animals
        }
        return new float[]{1.0f, 1.0f, 1.0f}; // White default
    }
}