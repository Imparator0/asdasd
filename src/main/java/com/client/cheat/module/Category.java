package com.client.cheat.module;

public enum Category {
    COMBAT("Combat"),
    MOVEMENT("Movement"),
    PLAYER("Player"),
    RENDER("Render"),
    WORLD("World"),
    MISC("Misc");
    
    private String name;
    
    Category(String name) {
        this.name = name;
    }
    
    public String getName() {
        return name;
    }
}