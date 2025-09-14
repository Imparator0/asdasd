package com.client.cheat.hud;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.FontRenderer;

public abstract class HudComponent {
    
    protected Minecraft mc = Minecraft.getMinecraft();
    protected FontRenderer fontRenderer = mc.fontRendererObj;
    
    private String name;
    private int x, y;
    private boolean enabled = true;
    
    public HudComponent(String name, int x, int y) {
        this.name = name;
        this.x = x;
        this.y = y;
    }
    
    public abstract void render();
    
    // Getters and setters
    public String getName() {
        return name;
    }
    
    public int getX() {
        return x;
    }
    
    public void setX(int x) {
        this.x = x;
    }
    
    public int getY() {
        return y;
    }
    
    public void setY(int y) {
        this.y = y;
    }
    
    public boolean isEnabled() {
        return enabled;
    }
    
    public void setEnabled(boolean enabled) {
        this.enabled = enabled;
    }
}