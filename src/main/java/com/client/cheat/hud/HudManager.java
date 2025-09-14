package com.client.cheat.hud;

import com.client.cheat.CheatClient;
import com.client.cheat.event.EventTarget;
import com.client.cheat.event.events.EventRender2D;
import com.client.cheat.hud.components.*;
import net.minecraft.client.Minecraft;

import java.util.ArrayList;
import java.util.List;

public class HudManager {
    
    private List<HudComponent> components = new ArrayList<>();
    private Minecraft mc = Minecraft.getMinecraft();
    
    public HudManager() {
        components.add(new Watermark());
        components.add(new ModuleList());
        components.add(new Coordinates());
        components.add(new FPS());
        components.add(new Ping());
        
        CheatClient.eventManager.register(this);
    }
    
    @EventTarget
    public void onRender2D(EventRender2D event) {
        for (HudComponent component : components) {
            if (component.isEnabled()) {
                component.render();
            }
        }
    }
    
    public List<HudComponent> getComponents() {
        return components;
    }
}