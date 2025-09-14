package com.client.cheat.command;

import net.minecraft.client.Minecraft;
import net.minecraft.util.ChatComponentText;

public abstract class Command {
    
    protected Minecraft mc = Minecraft.getMinecraft();
    
    private String name;
    private String description;
    private String usage;
    private String[] aliases;
    
    public Command(String name, String description, String usage, String... aliases) {
        this.name = name;
        this.description = description;
        this.usage = usage;
        this.aliases = aliases;
    }
    
    public abstract void execute(String[] args);
    
    protected void sendMessage(String message) {
        mc.thePlayer.addChatMessage(new ChatComponentText("§7[§bCheat§7] §f" + message));
    }
    
    protected void sendError(String message) {
        mc.thePlayer.addChatMessage(new ChatComponentText("§7[§bCheat§7] §c" + message));
    }
    
    // Getters
    public String getName() {
        return name;
    }
    
    public String getDescription() {
        return description;
    }
    
    public String getUsage() {
        return usage;
    }
    
    public String[] getAliases() {
        return aliases;
    }
}