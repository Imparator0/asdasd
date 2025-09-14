package com.client.cheat.event.events;

import com.client.cheat.event.Event;
import net.minecraft.network.Packet;

public class EventSendPacket extends Event {
    
    private Packet packet;
    
    public EventSendPacket(Packet packet) {
        this.packet = packet;
    }
    
    public Packet getPacket() {
        return packet;
    }
}