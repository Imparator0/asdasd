package com.client.cheat.command.commands;

import com.client.cheat.CheatClient;
import com.client.cheat.command.Command;
import com.client.cheat.module.Module;

public class ToggleCommand extends Command {
    
    public ToggleCommand() {
        super("toggle", "Toggle a module", "toggle <module>", "t");
    }
    
    @Override
    public void execute(String[] args) {
        if (args.length != 1) {
            sendError("Usage: " + getUsage());
            return;
        }
        
        Module module = CheatClient.moduleManager.getModule(args[0]);
        if (module == null) {
            sendError("Module not found: " + args[0]);
            return;
        }
        
        module.toggle();
        sendMessage("§7Toggled §b" + module.getName() + " §7" + (module.isEnabled() ? "§aON" : "§cOFF"));
    }
}