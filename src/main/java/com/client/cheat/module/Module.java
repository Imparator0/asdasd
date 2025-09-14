package com.client.cheat.module;

import com.client.cheat.CheatClient;
import com.client.cheat.setting.Setting;
import net.minecraft.client.Minecraft;

import java.util.ArrayList;
import java.util.List;

public abstract class Module {
    
    protected Minecraft mc = Minecraft.getMinecraft();
    
    private String name;
    private String description;
    private int keyBind;
    private Category category;
    private boolean enabled;
    private boolean visible = true;
    
    private List<Setting> settings = new ArrayList<>();
    
    public Module(String name, String description, int keyBind, Category category) {
        this.name = name;
        this.description = description;
        this.keyBind = keyBind;
        this.category = category;
    }
    
    public void toggle() {
        setEnabled(!enabled);
    }
    
    public void setEnabled(boolean enabled) {
        this.enabled = enabled;
        
        if (enabled) {
            onEnable();
            CheatClient.eventManager.register(this);
        } else {
            onDisable();
            CheatClient.eventManager.unregister(this);
        }
    }
    
    public abstract void onEnable();
    public abstract void onDisable();
    
    // Getters and setters
    public String getName() {
        return name;
    }
    
    public String getDescription() {
        return description;
    }
    
    public int getKeyBind() {
        return keyBind;
    }
    
    public void setKeyBind(int keyBind) {
        this.keyBind = keyBind;
    }
    
    public Category getCategory() {
        return category;
    }
    
    public boolean isEnabled() {
        return enabled;
    }
    
    public boolean isVisible() {
        return visible;
    }
    
    public void setVisible(boolean visible) {
        this.visible = visible;
    }
    
    public List<Setting> getSettings() {
        return settings;
    }
    
    public void addSetting(Setting setting) {
        settings.add(setting);
    }
}