package com.client.cheat.event.events;

import com.client.cheat.event.Event;

public class EventUpdate extends Event {
    
    public static enum Type {
        PRE, POST
    }
    
    private Type type;
    
    public EventUpdate(Type type) {
        this.type = type;
    }
    
    public Type getType() {
        return type;
    }
}