package com.client.cheat.module.modules.render;

import com.client.cheat.event.EventTarget;
import com.client.cheat.event.events.EventRender3D;
import com.client.cheat.module.Category;
import com.client.cheat.module.Module;
import com.client.cheat.setting.Setting;
import com.client.cheat.utils.RenderUtils;
import net.minecraft.client.gui.FontRenderer;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.monster.EntityMob;
import net.minecraft.entity.passive.EntityAnimal;
import net.minecraft.entity.player.EntityPlayer;
import org.lwjgl.input.Keyboard;
import org.lwjgl.opengl.GL11;

public class NameTags extends Module {
    
    private Setting players = new Setting("Players", true);
    private Setting mobs = new Setting("Mobs", true);
    private Setting animals = new Setting("Animals", false);
    private Setting health = new Setting("Health", true);
    private Setting distance = new Setting("Distance", true);
    private Setting background = new Setting("Background", true);
    
    public NameTags() {
        super("NameTags", "Custom name tags for entities", Keyboard.KEY_NONE, Category.RENDER);
        addSetting(players);
        addSetting(mobs);
        addSetting(animals);
        addSetting(health);
        addSetting(distance);
        addSetting(background);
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
            
            renderNameTag(livingBase, event.getPartialTicks());
        }
    }
    
    private void renderNameTag(EntityLivingBase entity, float partialTicks) {
        double x = entity.lastTickPosX + (entity.posX - entity.lastTickPosX) * partialTicks - mc.getRenderManager().viewerPosX;
        double y = entity.lastTickPosY + (entity.posY - entity.lastTickPosY) * partialTicks - mc.getRenderManager().viewerPosY + entity.height + 0.5;
        double z = entity.lastTickPosZ + (entity.posZ - entity.lastTickPosZ) * partialTicks - mc.getRenderManager().viewerPosZ;
        
        String name = entity.getName();
        
        if ((Boolean) health.getValue() && entity instanceof EntityLivingBase) {
            EntityLivingBase living = (EntityLivingBase) entity;
            name += " §c" + (int) living.getHealth() + "HP";
        }
        
        if ((Boolean) distance.getValue()) {
            double dist = mc.thePlayer.getDistanceToEntity(entity);
            name += " §7[" + String.format("%.1f", dist) + "m]";
        }
        
        FontRenderer fontRenderer = mc.fontRendererObj;
        float scale = 0.02f;
        int width = fontRenderer.getStringWidth(name) / 2;
        
        GlStateManager.pushMatrix();
        GlStateManager.translate(x, y, z);
        GlStateManager.rotate(-mc.getRenderManager().playerViewY, 0.0F, 1.0F, 0.0F);
        GlStateManager.rotate(mc.getRenderManager().playerViewX, 1.0F, 0.0F, 0.0F);
        GlStateManager.scale(-scale, -scale, scale);
        
        GlStateManager.disableLighting();
        GlStateManager.depthMask(false);
        GlStateManager.disableDepth();
        GlStateManager.enableBlend();
        GlStateManager.tryBlendFuncSeparate(770, 771, 1, 0);
        
        if ((Boolean) background.getValue()) {
            RenderUtils.drawRect(-width - 2, -2, width + 2, 10, 0x80000000);
        }
        
        fontRenderer.drawString(name, -width, 0, -1, true);
        
        GlStateManager.enableDepth();
        GlStateManager.depthMask(true);
        GlStateManager.enableLighting();
        GlStateManager.disableBlend();
        GlStateManager.popMatrix();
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
}