# Minecraft 1.8.9 Cheat Client

A comprehensive cheat client for Minecraft 1.8.9 with advanced features and a modern architecture.

## Features

### Core Systems
- **Event System**: Advanced event-driven architecture with priority support
- **Module System**: Modular design with categorized modules
- **Command System**: In-game command interface with prefix support (default: `.`)
- **ClickGUI**: Modern graphical user interface for module management
- **HUD System**: Customizable on-screen display components

### Combat Modules
- **KillAura**: Automatically attacks nearby entities with customizable settings
- **AntiKnockback**: Reduces or eliminates knockback effects
- **Criticals**: Forces critical hits on attacks

### Movement Modules  
- **Fly**: Enables creative-style flight with speed control
- **Speed**: Increases movement speed with various modes
- **Sprint**: Automatically sprints when moving forward
- **NoFall**: Prevents fall damage

### Render Modules
- **ESP**: Shows entities through walls with colored boxes/outlines
- **NameTags**: Custom name tags with health, distance, and styling
- **Tracers**: Draws lines to entities
- **Fullbright**: Removes darkness for better visibility

### Player Modules
- **FastEat**: Eat items faster
- **NoHurtCam**: Removes hurt camera shake effect

### World Modules
- **ChestStealer**: Automatically steals items from chests

### HUD Components
- **Watermark**: Client name and version display
- **ModuleList**: Shows enabled modules (arraylist)
- **Coordinates**: Current player position
- **FPS**: Frames per second counter
- **Ping**: Network latency display

## Installation

1. Make sure you have Minecraft 1.8.9 and Minecraft Forge 11.15.1.2318 installed
2. Build the mod using `./gradlew build`
3. Place the generated jar file in your mods folder
4. Launch Minecraft with the Forge profile

## Usage

### Basic Controls
- **Right Shift**: Open ClickGUI
- **R**: Toggle KillAura
- **F**: Toggle Fly
- **V**: Toggle Speed

### Commands
All commands use the `.` prefix by default:

- `.help` - Show all available commands
- `.toggle <module>` - Toggle a module on/off
- `.bind <module> <key>` - Bind a key to a module
- `.config save/load <name>` - Save or load configurations

### ClickGUI
- **Left Click**: Toggle modules
- **Right Click**: Expand/collapse categories
- **Drag**: Move panels around
- **Scroll**: Navigate through modules in categories

## Module Settings

Many modules include customizable settings:

### KillAura Settings
- **Range**: Attack range (default: 4.0)
- **APS**: Attacks per second (default: 10.0)
- **Players**: Target players (default: true)
- **Mobs**: Target monsters (default: true)
- **Animals**: Target animals (default: false)

### ESP Settings
- **Players**: Show players (default: true)
- **Mobs**: Show monsters (default: true)
- **Animals**: Show animals (default: false)
- **Box**: Show filled boxes (default: true)
- **Outline**: Show outlines (default: true)

### NameTags Settings
- **Health**: Show health (default: true)
- **Distance**: Show distance (default: true)
- **Background**: Show background (default: true)

## Development

### Project Structure
```
src/main/java/com/client/cheat/
├── CheatClient.java              # Main mod class
├── event/                        # Event system
│   ├── EventManager.java
│   ├── Event.java
│   └── events/
├── module/                       # Module system
│   ├── ModuleManager.java
│   ├── Module.java
│   ├── Category.java
│   └── modules/
├── command/                      # Command system
│   ├── CommandManager.java
│   ├── Command.java
│   └── commands/
├── gui/clickgui/                # ClickGUI
│   ├── ClickGUI.java
│   └── Panel.java
├── hud/                         # HUD system
│   ├── HudManager.java
│   ├── HudComponent.java
│   └── components/
├── mixins/                      # Mixin integration
└── utils/                       # Utility classes
```

### Adding New Modules

1. Create a new class extending `Module`
2. Implement `onEnable()` and `onDisable()` methods
3. Add event listeners using `@EventTarget`
4. Register the module in `ModuleManager.init()`

Example:
```java
public class ExampleModule extends Module {
    public ExampleModule() {
        super("Example", "Example module", Keyboard.KEY_NONE, Category.MISC);
    }
    
    @Override
    public void onEnable() {
        // Module enabled
    }
    
    @Override
    public void onDisable() {
        // Module disabled
    }
    
    @EventTarget
    public void onUpdate(EventUpdate event) {
        // Update logic
    }
}
```

## Disclaimer

This cheat client is for educational purposes only. Use responsibly and in accordance with server rules and Minecraft's Terms of Service. The developers are not responsible for any consequences of using this software.

## License

This project is provided as-is for educational purposes. Please respect intellectual property rights and use responsibly.