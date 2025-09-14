package com.client.cheat.event.events;

import com.client.cheat.event.Event;

public class EventKey extends Event {
    
    private int key;
    
    public EventKey(int key) {
        this.key = key;
    }
    
    public int getKey() {
        return key;
    }
}