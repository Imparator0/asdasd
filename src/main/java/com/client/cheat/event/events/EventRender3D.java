package com.client.cheat.event.events;

import com.client.cheat.event.Event;

public class EventRender3D extends Event {
    
    private float partialTicks;
    
    public EventRender3D(float partialTicks) {
        this.partialTicks = partialTicks;
    }
    
    public float getPartialTicks() {
        return partialTicks;
    }
}