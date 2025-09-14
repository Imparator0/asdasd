package com.client.cheat.gui.clickgui;

import com.client.cheat.CheatClient;
import com.client.cheat.module.Category;
import com.client.cheat.module.Module;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.client.gui.ScaledResolution;
import org.lwjgl.input.Mouse;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class ClickGUI extends GuiScreen {
    
    private List<Panel> panels = new ArrayList<>();
    
    public ClickGUI() {
        int x = 10;
        for (Category category : Category.values()) {
            panels.add(new Panel(category, x, 10));
            x += 120;
        }
    }
    
    @Override
    public void initGui() {
        
    }
    
    @Override
    public void drawScreen(int mouseX, int mouseY, float partialTicks) {
        drawDefaultBackground();
        
        for (Panel panel : panels) {
            panel.drawPanel(mouseX, mouseY);
        }
        
        super.drawScreen(mouseX, mouseY, partialTicks);
    }
    
    @Override
    protected void mouseClicked(int mouseX, int mouseY, int mouseButton) throws IOException {
        for (Panel panel : panels) {
            panel.mouseClicked(mouseX, mouseY, mouseButton);
        }
        super.mouseClicked(mouseX, mouseY, mouseButton);
    }
    
    @Override
    protected void mouseReleased(int mouseX, int mouseY, int state) {
        for (Panel panel : panels) {
            panel.mouseReleased(mouseX, mouseY, state);
        }
        super.mouseReleased(mouseX, mouseY, state);
    }
    
    @Override
    public void handleMouseInput() throws IOException {
        super.handleMouseInput();
        
        int mouseX = Mouse.getEventX() * this.width / this.mc.displayWidth;
        int mouseY = this.height - Mouse.getEventY() * this.height / this.mc.displayHeight - 1;
        
        for (Panel panel : panels) {
            panel.handleScroll(mouseX, mouseY, Mouse.getEventDWheel());
        }
    }
    
    @Override
    public boolean doesGuiPauseGame() {
        return false;
    }
}