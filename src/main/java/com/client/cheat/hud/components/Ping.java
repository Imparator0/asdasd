package com.client.cheat.hud.components;

import com.client.cheat.hud.HudComponent;
import net.minecraft.client.gui.ScaledResolution;
import net.minecraft.client.network.NetworkPlayerInfo;

public class Ping extends HudComponent {
    
    public Ping() {
        super("Ping", 0, 0);
    }
    
    @Override
    public void render() {
        if (mc.thePlayer == null || mc.getNetHandler() == null) return;
        
        ScaledResolution sr = new ScaledResolution(mc);
        
        NetworkPlayerInfo playerInfo = mc.getNetHandler().getPlayerInfo(mc.thePlayer.getUniqueID());
        int ping = playerInfo != null ? playerInfo.getResponseTime() : 0;
        
        String pingText = "§7Ping: §f" + ping + "ms";
        
        int textX = 5;
        int textY = sr.getScaledHeight() - 40;
        
        fontRenderer.drawStringWithShadow(pingText, textX, textY, -1);
    }
}