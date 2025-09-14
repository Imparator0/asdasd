package com.client.cheat.module.modules.combat;

import com.client.cheat.module.Category;
import com.client.cheat.module.Module;
import com.client.cheat.setting.Setting;
import org.lwjgl.input.Keyboard;

public class AntiKnockback extends Module {
    
    private Setting horizontal = new Setting("Horizontal", 100.0);
    private Setting vertical = new Setting("Vertical", 100.0);
    
    public AntiKnockback() {
        super("AntiKnockback", "Reduces knockback taken", Keyboard.KEY_NONE, Category.COMBAT);
        addSetting(horizontal);
        addSetting(vertical);
    }
    
    @Override
    public void onEnable() {
        
    }
    
    @Override
    public void onDisable() {
        
    }
}