package com.client.cheat.module.modules.world;

import com.client.cheat.module.Category;
import com.client.cheat.module.Module;
import org.lwjgl.input.Keyboard;

public class ChestStealer extends Module {
    
    public ChestStealer() {
        super("ChestStealer", "Automatically steals from chests", Keyboard.KEY_NONE, Category.WORLD);
    }
    
    @Override
    public void onEnable() {
        
    }
    
    @Override
    public void onDisable() {
        
    }
}