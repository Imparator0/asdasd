package com.client.cheat.command.commands;

import com.client.cheat.command.Command;

public class ConfigCommand extends Command {
    
    public ConfigCommand() {
        super("config", "Manage configs", "config <save/load> <name>", "c");
    }
    
    @Override
    public void execute(String[] args) {
        if (args.length < 1) {
            sendError("Usage: " + getUsage());
            return;
        }
        
        String action = args[0].toLowerCase();
        
        switch (action) {
            case "save":
                if (args.length != 2) {
                    sendError("Usage: config save <name>");
                    return;
                }
                sendMessage("§7Saved config: §b" + args[1]);
                break;
                
            case "load":
                if (args.length != 2) {
                    sendError("Usage: config load <name>");
                    return;
                }
                sendMessage("§7Loaded config: §b" + args[1]);
                break;
                
            default:
                sendError("Invalid action. Use save or load");
                break;
        }
    }
}