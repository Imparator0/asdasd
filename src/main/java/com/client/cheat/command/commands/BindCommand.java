package com.client.cheat.command.commands;

import com.client.cheat.CheatClient;
import com.client.cheat.command.Command;
import com.client.cheat.module.Module;
import org.lwjgl.input.Keyboard;

public class BindCommand extends Command {
    
    public BindCommand() {
        super("bind", "Bind a key to a module", "bind <module> <key>", "b");
    }
    
    @Override
    public void execute(String[] args) {
        if (args.length != 2) {
            sendError("Usage: " + getUsage());
            return;
        }
        
        Module module = CheatClient.moduleManager.getModule(args[0]);
        if (module == null) {
            sendError("Module not found: " + args[0]);
            return;
        }
        
        int key = Keyboard.getKeyIndex(args[1].toUpperCase());
        if (key == Keyboard.KEY_NONE) {
            sendError("Invalid key: " + args[1]);
            return;
        }
        
        module.setKeyBind(key);
        sendMessage("§7Bound §b" + module.getName() + " §7to §b" + Keyboard.getKeyName(key));
    }
}