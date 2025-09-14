package com.client.cheat.hud.components;

import com.client.cheat.hud.HudComponent;
import net.minecraft.client.gui.ScaledResolution;

public class Coordinates extends HudComponent {
    
    public Coordinates() {
        super("Coordinates", 0, 0);
    }
    
    @Override
    public void render() {
        if (mc.thePlayer == null) return;
        
        ScaledResolution sr = new ScaledResolution(mc);
        
        int x = (int) mc.thePlayer.posX;
        int y = (int) mc.thePlayer.posY;
        int z = (int) mc.thePlayer.posZ;
        
        String coords = String.format("§7XYZ: §f%d, %d, %d", x, y, z);
        
        int textX = 5;
        int textY = sr.getScaledHeight() - 20;
        
        fontRenderer.drawStringWithShadow(coords, textX, textY, -1);
    }
}