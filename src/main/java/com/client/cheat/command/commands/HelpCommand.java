package com.client.cheat.command.commands;

import com.client.cheat.CheatClient;
import com.client.cheat.command.Command;

public class HelpCommand extends Command {
    
    public HelpCommand() {
        super("help", "List all commands", "help", "h");
    }
    
    @Override
    public void execute(String[] args) {
        sendMessage("§b§lCheat Client Commands:");
        sendMessage("§7Prefix: §b" + CheatClient.commandManager.getPrefix());
        sendMessage("");
        
        for (Command command : CheatClient.commandManager.getCommands()) {
            sendMessage("§b" + command.getName() + " §7- " + command.getDescription());
            sendMessage("  §7Usage: §f" + CheatClient.commandManager.getPrefix() + command.getUsage());
        }
    }
}