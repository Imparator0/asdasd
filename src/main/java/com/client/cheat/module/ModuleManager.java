package com.client.cheat.module;

import com.client.cheat.CheatClient;
import com.client.cheat.event.EventTarget;
import com.client.cheat.event.events.EventKey;
import com.client.cheat.module.modules.combat.*;
import com.client.cheat.module.modules.movement.*;
import com.client.cheat.module.modules.player.*;
import com.client.cheat.module.modules.render.*;
import com.client.cheat.module.modules.world.*;
import com.client.cheat.module.modules.misc.*;

import java.util.ArrayList;
import java.util.List;

public class ModuleManager {
    
    private List<Module> modules = new ArrayList<>();
    
    public void init() {
        // Combat modules
        modules.add(new KillAura());
        modules.add(new AntiKnockback());
        modules.add(new Criticals());
        
        // Movement modules
        modules.add(new Fly());
        modules.add(new Speed());
        modules.add(new Sprint());
        modules.add(new NoFall());
        
        // Player modules
        modules.add(new FastEat());
        modules.add(new NoHurtCam());
        
        // Render modules
        modules.add(new ESP());
        modules.add(new Tracers());
        modules.add(new NameTags());
        modules.add(new Fullbright());
        
        // World modules
        modules.add(new ChestStealer());
        
        // Misc modules
        modules.add(new ClickGUI());
        
        CheatClient.eventManager.register(this);
    }
    
    @EventTarget
    public void onKey(EventKey event) {
        for (Module module : modules) {
            if (module.getKeyBind() == event.getKey()) {
                module.toggle();
            }
        }
    }
    
    public Module getModule(String name) {
        for (Module module : modules) {
            if (module.getName().equalsIgnoreCase(name)) {
                return module;
            }
        }
        return null;
    }
    
    public Module getModule(Class<? extends Module> clazz) {
        for (Module module : modules) {
            if (module.getClass() == clazz) {
                return module;
            }
        }
        return null;
    }
    
    public List<Module> getModules() {
        return modules;
    }
    
    public List<Module> getModulesInCategory(Category category) {
        List<Module> modulesInCategory = new ArrayList<>();
        for (Module module : modules) {
            if (module.getCategory() == category) {
                modulesInCategory.add(module);
            }
        }
        return modulesInCategory;
    }
    
    public List<Module> getEnabledModules() {
        List<Module> enabledModules = new ArrayList<>();
        for (Module module : modules) {
            if (module.isEnabled()) {
                enabledModules.add(module);
            }
        }
        return enabledModules;
    }
}