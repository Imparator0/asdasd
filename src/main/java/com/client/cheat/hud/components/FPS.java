package com.client.cheat.hud.components;

import com.client.cheat.hud.HudComponent;
import net.minecraft.client.gui.ScaledResolution;

public class FPS extends HudComponent {
    
    public FPS() {
        super("FPS", 0, 0);
    }
    
    @Override
    public void render() {
        ScaledResolution sr = new ScaledResolution(mc);
        
        String fps = "§7FPS: §f" + mc.getDebugFPS();
        
        int textX = 5;
        int textY = sr.getScaledHeight() - 30;
        
        fontRenderer.drawStringWithShadow(fps, textX, textY, -1);
    }
}