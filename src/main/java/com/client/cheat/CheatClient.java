package com.client.cheat;

import com.client.cheat.event.EventManager;
import com.client.cheat.module.ModuleManager;
import com.client.cheat.command.CommandManager;
import com.client.cheat.gui.clickgui.ClickGUI;
import com.client.cheat.hud.HudManager;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.event.FMLInitializationEvent;
import net.minecraftforge.fml.common.event.FMLPreInitializationEvent;
import org.lwjgl.input.Keyboard;

@Mod(modid = CheatClient.MODID, version = CheatClient.VERSION, name = CheatClient.NAME)
public class CheatClient {
    
    public static final String MODID = "cheatclient";
    public static final String VERSION = "1.0";
    public static final String NAME = "Cheat Client";
    
    @Mod.Instance(MODID)
    public static CheatClient instance;
    
    public static EventManager eventManager;
    public static ModuleManager moduleManager;
    public static CommandManager commandManager;
    public static ClickGUI clickGUI;
    public static HudManager hudManager;
    
    @Mod.EventHandler
    public void preInit(FMLPreInitializationEvent event) {
        
    }
    
    @Mod.EventHandler
    public void init(FMLInitializationEvent event) {
        System.out.println("[" + NAME + "] Initializing client...");
        
        eventManager = new EventManager();
        moduleManager = new ModuleManager();
        commandManager = new CommandManager();
        clickGUI = new ClickGUI();
        hudManager = new HudManager();
        
        moduleManager.init();
        commandManager.init();
        
        System.out.println("[" + NAME + "] Client initialized successfully!");
    }
}