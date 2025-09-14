package com.client.cheat.hud.components;

import com.client.cheat.CheatClient;
import com.client.cheat.hud.HudComponent;
import com.client.cheat.module.Module;
import net.minecraft.client.gui.ScaledResolution;

import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

public class ModuleList extends HudComponent {
    
    public ModuleList() {
        super("ModuleList", 0, 0);
    }
    
    @Override
    public void render() {
        ScaledResolution sr = new ScaledResolution(mc);
        
        List<Module> enabledModules = CheatClient.moduleManager.getEnabledModules()
                .stream()
                .filter(Module::isVisible)
                .sorted(Comparator.comparingInt(m -> -fontRenderer.getStringWidth(m.getName())))
                .collect(Collectors.toList());
        
        int y = 2;
        for (Module module : enabledModules) {
            String moduleName = module.getName();
            int x = sr.getScaledWidth() - fontRenderer.getStringWidth(moduleName) - 2;
            
            fontRenderer.drawStringWithShadow("§b" + moduleName, x, y, -1);
            y += 10;
        }
    }
}