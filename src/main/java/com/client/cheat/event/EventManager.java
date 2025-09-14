package com.client.cheat.event;

import java.lang.reflect.Method;
import java.util.*;
import java.util.concurrent.CopyOnWriteArrayList;

public class EventManager {
    
    private final Map<Class<? extends Event>, CopyOnWriteArrayList<MethodData>> registry = new HashMap<>();
    
    public void register(Object obj) {
        for (Method method : obj.getClass().getDeclaredMethods()) {
            if (!method.isAnnotationPresent(EventTarget.class)) continue;
            
            if (method.getParameterTypes().length != 1) continue;
            
            if (!Event.class.isAssignableFrom(method.getParameterTypes()[0])) continue;
            
            Class<? extends Event> eventClass = (Class<? extends Event>) method.getParameterTypes()[0];
            
            MethodData methodData = new MethodData(obj, method, method.getAnnotation(EventTarget.class).priority());
            
            if (!registry.containsKey(eventClass)) {
                registry.put(eventClass, new CopyOnWriteArrayList<>());
            }
            
            registry.get(eventClass).add(methodData);
            registry.get(eventClass).sort((o1, o2) -> Byte.compare(o2.priority, o1.priority));
        }
    }
    
    public void unregister(Object obj) {
        registry.values().forEach(methodDataList -> methodDataList.removeIf(methodData -> methodData.source.equals(obj)));
    }
    
    public void call(Event event) {
        CopyOnWriteArrayList<MethodData> methodDataList = registry.get(event.getClass());
        if (methodDataList != null) {
            for (MethodData methodData : methodDataList) {
                try {
                    methodData.method.invoke(methodData.source, event);
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        }
    }
    
    private static class MethodData {
        private final Object source;
        private final Method method;
        private final byte priority;
        
        public MethodData(Object source, Method method, byte priority) {
            this.source = source;
            this.method = method;
            this.priority = priority;
        }
    }
}