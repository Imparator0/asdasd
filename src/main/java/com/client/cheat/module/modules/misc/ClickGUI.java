package com.client.cheat.module.modules.misc;

import com.client.cheat.CheatClient;
import com.client.cheat.module.Category;
import com.client.cheat.module.Module;
import org.lwjgl.input.Keyboard;

public class ClickGUI extends Module {
    
    public ClickGUI() {
        super("ClickGUI", "Opens the ClickGUI", Keyboard.KEY_RSHIFT, Category.MISC);
    }
    
    @Override
    public void onEnable() {
        mc.displayGuiScreen(CheatClient.clickGUI);
        setEnabled(false);
    }
    
    @Override
    public void onDisable() {
        
    }
}