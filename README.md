# PlayerLocater
It's a plugin that was developed as a hobby project. At first it was only for learning purposes, but maybe it has a use case?

_**⚠️Some of the existing functions are not useful. Like the group command.⚠️**_

## What can I do with it?
### Track Command 
```
/pos track <player>
/pos untrack <player>
```

![A player executes the /pos track <player> command. A BossBar then appears, showing the position of the player to be tracked. The boss bar updates every 5 seconds. Then the player executes the /pos untrack <player> command and the boss bar with the position disappears again](https://i.imgur.com/Vqg0B9w.gif)
### WayPoint Command
```
/pos waypoint save <name>
/pos waypoint remove <name>
```
**Positions are saved in the "positions.json" file**
![The player executes the /pos waypoint save <name> command. After executing the command, a message appears stating that the position has been successfully saved. When the /pos waypoint remove <name> command is executed, the position is deleted again and another success message appears](https://i.imgur.com/gjixfSH.gif)
### Position in Tab
![When the player moves, you can see that the current position is always displayed in the tab bar.](https://i.imgur.com/m8QMZRj.gif)

## Multiple Language:
Aviable:
- English (lang_en)
- German (lang_de)

**You can change the language in the config.yml File**

 
> To add your own language, you can create a file in the "language" folder of the plugin folder (PlayerLocater) and set the language in the config.yml file to the filename without the ".yml" extension.
> 
