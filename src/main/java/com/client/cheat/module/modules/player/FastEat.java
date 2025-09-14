package com.client.cheat.module.modules.player;

import com.client.cheat.module.Category;
import com.client.cheat.module.Module;
import org.lwjgl.input.Keyboard;

public class FastEat extends Module {
    
    public FastEat() {
        super("FastEat", "Eat items faster", Keyboard.KEY_NONE, Category.PLAYER);
    }
    
    @Override
    public void onEnable() {
        
    }
    
    @Override
    public void onDisable() {
        
    }
}