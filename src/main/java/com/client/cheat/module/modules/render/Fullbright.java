package com.client.cheat.module.modules.render;

import com.client.cheat.module.Category;
import com.client.cheat.module.Module;
import org.lwjgl.input.Keyboard;

public class Fullbright extends Module {
    
    private float oldGamma;
    
    public Fullbright() {
        super("Fullbright", "Removes darkness", Keyboard.KEY_NONE, Category.RENDER);
    }
    
    @Override
    public void onEnable() {
        oldGamma = mc.gameSettings.gammaSetting;
        mc.gameSettings.gammaSetting = 100.0f;
    }
    
    @Override
    public void onDisable() {
        mc.gameSettings.gammaSetting = oldGamma;
    }
}