package com.client.cheat.module.modules.combat;

import com.client.cheat.module.Category;
import com.client.cheat.module.Module;
import org.lwjgl.input.Keyboard;

public class Criticals extends Module {
    
    public Criticals() {
        super("Criticals", "Always deals critical hits", Keyboard.KEY_NONE, Category.COMBAT);
    }
    
    @Override
    public void onEnable() {
        
    }
    
    @Override
    public void onDisable() {
        
    }
}