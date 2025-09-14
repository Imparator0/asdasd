package com.client.cheat.command;

import com.client.cheat.CheatClient;
import com.client.cheat.command.commands.*;
import com.client.cheat.event.EventTarget;
import com.client.cheat.event.events.EventSendPacket;
import net.minecraft.client.Minecraft;
import net.minecraft.network.play.client.C01PacketChatMessage;
import net.minecraft.util.ChatComponentText;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class CommandManager {
    
    private List<Command> commands = new ArrayList<>();
    private String prefix = ".";
    private Minecraft mc = Minecraft.getMinecraft();
    
    public void init() {
        commands.add(new ToggleCommand());
        commands.add(new BindCommand());
        commands.add(new HelpCommand());
        commands.add(new ConfigCommand());
        
        CheatClient.eventManager.register(this);
    }
    
    @EventTarget
    public void onSendPacket(EventSendPacket event) {
        if (event.getPacket() instanceof C01PacketChatMessage) {
            C01PacketChatMessage packet = (C01PacketChatMessage) event.getPacket();
            String message = packet.getMessage();
            
            if (message.startsWith(prefix)) {
                event.setCancelled(true);
                
                String[] args = message.substring(prefix.length()).split(" ");
                String commandName = args[0];
                String[] commandArgs = Arrays.copyOfRange(args, 1, args.length);
                
                Command command = getCommand(commandName);
                if (command != null) {
                    try {
                        command.execute(commandArgs);
                    } catch (Exception e) {
                        sendMessage("§cError executing command: " + e.getMessage());
                    }
                } else {
                    sendMessage("§cCommand not found: " + commandName);
                    sendMessage("§7Type §b" + prefix + "help §7for a list of commands");
                }
            }
        }
    }
    
    public Command getCommand(String name) {
        for (Command command : commands) {
            if (command.getName().equalsIgnoreCase(name)) {
                return command;
            }
            
            for (String alias : command.getAliases()) {
                if (alias.equalsIgnoreCase(name)) {
                    return command;
                }
            }
        }
        return null;
    }
    
    public List<Command> getCommands() {
        return commands;
    }
    
    public String getPrefix() {
        return prefix;
    }
    
    public void setPrefix(String prefix) {
        this.prefix = prefix;
    }
    
    private void sendMessage(String message) {
        mc.thePlayer.addChatMessage(new ChatComponentText("§7[§bCheat§7] §f" + message));
    }
}