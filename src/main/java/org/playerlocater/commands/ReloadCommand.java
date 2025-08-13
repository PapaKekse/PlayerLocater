package org.playerlocater.commands;

import dev.jorel.commandapi.CommandAPIBukkitConfig;
import dev.jorel.commandapi.CommandAPICommand;
import net.kyori.adventure.text.Component;
import org.bukkit.ChatColor;
import org.playerlocater.Main;
import org.playerlocater.language.LanguageManager;

import java.io.File;

public class ReloadCommand {

    public static CommandAPICommand getCommand() {
        Main main = Main.getInstance();
        LanguageManager languageManager = main.getLanguageManager();

        return new CommandAPICommand("reload")
                .withPermission("position.reload")
                .executesPlayer((sender, args) -> {
                    main.reloadConfig();
                    File previousLanguageFile = languageManager.getActualLanguageFile();
                    if (languageManager.reloadLanguage()) {
                        sender.sendMessage(main.getPrefix().append(Component.text(languageManager.getMessage("command.reload.reload_success"))));
                        return;
                    }
                    main.getConfig().set("language", previousLanguageFile.getName().replace(".json", ""));
                    main.saveConfig();
                    sender.sendMessage(main.getPrefix().append(Component.text(languageManager.getMessage("command.reload.reload_fail").replace("%language-name%", previousLanguageFile.getName()))));
                    languageManager.reloadLanguage();
                });
    }

}
