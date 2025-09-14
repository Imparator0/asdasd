package com.client.cheat.setting;

public class Setting {
    
    private String name;
    private Object value;
    private Object defaultValue;
    
    public Setting(String name, Object value) {
        this.name = name;
        this.value = value;
        this.defaultValue = value;
    }
    
    public String getName() {
        return name;
    }
    
    public Object getValue() {
        return value;
    }
    
    public void setValue(Object value) {
        this.value = value;
    }
    
    public Object getDefaultValue() {
        return defaultValue;
    }
    
    public boolean isBoolean() {
        return value instanceof Boolean;
    }
    
    public boolean isNumber() {
        return value instanceof Number;
    }
    
    public boolean isString() {
        return value instanceof String;
    }
    
    public boolean isMode() {
        return value instanceof String && defaultValue instanceof String[];
    }
}