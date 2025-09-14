package com.client.cheat.gui.clickgui;

import com.client.cheat.CheatClient;
import com.client.cheat.module.Category;
import com.client.cheat.module.Module;
import com.client.cheat.utils.RenderUtils;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.FontRenderer;
import net.minecraft.client.gui.Gui;

import java.util.List;

public class Panel {
    
    private Category category;
    private int x, y;
    private int width = 110;
    private int height = 20;
    private boolean extended = true;
    private boolean dragging = false;
    private int dragX, dragY;
    private int scroll = 0;
    
    private Minecraft mc = Minecraft.getMinecraft();
    
    public Panel(Category category, int x, int y) {
        this.category = category;
        this.x = x;
        this.y = y;
    }
    
    public void drawPanel(int mouseX, int mouseY) {
        FontRenderer fr = mc.fontRendererObj;
        
        // Panel header
        RenderUtils.drawRect(x, y, x + width, y + height, 0xFF2C2C2C);
        RenderUtils.drawRect(x, y, x + width, y + height, 0xFF444444);
        fr.drawStringWithShadow(category.getName(), x + 5, y + 6, -1);
        
        if (extended) {
            List<Module> modules = CheatClient.moduleManager.getModulesInCategory(category);
            int moduleY = y + height;
            int visibleModules = 0;
            int maxVisible = 8; // Maximum visible modules before scrolling
            
            for (int i = scroll; i < modules.size() && visibleModules < maxVisible; i++) {
                Module module = modules.get(i);
                
                int color = module.isEnabled() ? 0xFF4CAF50 : 0xFF333333;
                RenderUtils.drawRect(x, moduleY, x + width, moduleY + height, color);
                RenderUtils.drawRect(x, moduleY, x + width, moduleY + 1, 0xFF555555);
                
                fr.drawStringWithShadow(module.getName(), x + 5, moduleY + 6, -1);
                
                moduleY += height;
                visibleModules++;
            }
            
            // Draw scrollbar if needed
            if (modules.size() > maxVisible) {
                int scrollbarHeight = maxVisible * height;
                int scrollbarY = y + height;
                int scrollbarWidth = 3;
                
                RenderUtils.drawRect(x + width - scrollbarWidth, scrollbarY, x + width, scrollbarY + scrollbarHeight, 0xFF555555);
                
                int thumbHeight = (int) ((double) maxVisible / modules.size() * scrollbarHeight);
                int thumbY = (int) (scrollbarY + ((double) scroll / (modules.size() - maxVisible)) * (scrollbarHeight - thumbHeight));
                
                RenderUtils.drawRect(x + width - scrollbarWidth, thumbY, x + width, thumbY + thumbHeight, 0xFFAAAAAA);
            }
        }
    }
    
    public void mouseClicked(int mouseX, int mouseY, int mouseButton) {
        // Check header click
        if (mouseX >= x && mouseX <= x + width && mouseY >= y && mouseY <= y + height) {
            if (mouseButton == 0) { // Left click
                dragging = true;
                dragX = mouseX - x;
                dragY = mouseY - y;
            } else if (mouseButton == 1) { // Right click
                extended = !extended;
            }
            return;
        }
        
        // Check module clicks
        if (extended && mouseX >= x && mouseX <= x + width) {
            List<Module> modules = CheatClient.moduleManager.getModulesInCategory(category);
            int moduleY = y + height;
            int visibleModules = 0;
            int maxVisible = 8;
            
            for (int i = scroll; i < modules.size() && visibleModules < maxVisible; i++) {
                Module module = modules.get(i);
                
                if (mouseY >= moduleY && mouseY <= moduleY + height) {
                    if (mouseButton == 0) { // Left click to toggle
                        module.toggle();
                    }
                    return;
                }
                
                moduleY += height;
                visibleModules++;
            }
        }
    }
    
    public void mouseReleased(int mouseX, int mouseY, int state) {
        dragging = false;
    }
    
    public void handleScroll(int mouseX, int mouseY, int wheel) {
        if (extended && mouseX >= x && mouseX <= x + width) {
            List<Module> modules = CheatClient.moduleManager.getModulesInCategory(category);
            int maxVisible = 8;
            
            if (modules.size() > maxVisible) {
                if (wheel > 0 && scroll > 0) {
                    scroll--;
                } else if (wheel < 0 && scroll < modules.size() - maxVisible) {
                    scroll++;
                }
            }
        }
    }
    
    public void updateDrag(int mouseX, int mouseY) {
        if (dragging) {
            x = mouseX - dragX;
            y = mouseY - dragY;
        }
    }
}