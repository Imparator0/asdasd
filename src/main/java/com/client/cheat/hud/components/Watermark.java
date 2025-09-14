package com.client.cheat.hud.components;

import com.client.cheat.CheatClient;
import com.client.cheat.hud.HudComponent;

public class Watermark extends HudComponent {
    
    public Watermark() {
        super("Watermark", 5, 5);
    }
    
    @Override
    public void render() {
        String text = "§b" + CheatClient.NAME + " §7v" + CheatClient.VERSION;
        fontRenderer.drawStringWithShadow(text, getX(), getY(), -1);
    }
}