package org.playerlocater.commands;

import net.md_5.bungee.api.chat.ClickEvent;
import net.md_5.bungee.api.chat.HoverEvent;
import net.md_5.bungee.api.chat.TextComponent;
import net.md_5.bungee.api.chat.hover.content.Text;
import net.minso.chathead.API.ChatHeadAPI;
import org.bukkit.Bukkit;
import org.bukkit.ChatColor;
import org.bukkit.Location;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.configuration.file.YamlConfiguration;
import org.bukkit.entity.Player;
import org.playerlocater.Main;
import org.playerlocater.groups.GroupManager;
import org.playerlocater.groups.InviteManager;
import org.playerlocater.groups.exceptions.DuplicateGroupException;
import org.playerlocater.groups.exceptions.GroupNotFoundException;
import org.playerlocater.utils.*;
import org.playerlocater.utils.Inventorys.MainGUI;

import java.io.File;
import java.io.IOException;
import java.util.Arrays;
import java.util.List;

public class Commands implements CommandExecutor {
    Main main;

    public Commands(Main main) {
        this.main = main;
    }

    @Override
    public boolean onCommand(CommandSender sender, Command command, String label, String[] args) {
        Settings settings = new Settings(main);

        PositionMessigeTransform transform = new PositionMessigeTransform();
        MainGUI gui = new MainGUI(main);
        GetPositionConfig getPositionConfig = new GetPositionConfig(main);
        Actionbarrequest actionbarrequest = new Actionbarrequest(main);
        Bossbarrequest bossbarrequest = new Bossbarrequest(main);

        if (sender instanceof Player) {
            Player p = (Player) sender;


            String Path = main.getDataFolder().getPath() + "/player-config";
            String filename = "/" + p.getUniqueId().toString() + ".yml";
            File file = new File(Path, filename);
            YamlConfiguration positions = YamlConfiguration.loadConfiguration(file);
            PositionMessigeTransform messigeTransform = new PositionMessigeTransform();

            List<String> list = Arrays.asList("share", "settings", "get", "debug", "help", "save", "remove", "track", "clear", "code", "group", "reload", "remove");

            if (args.length >= 1) {
                if (list.contains(args[0])) {

                    //p.openInventory(gui.MainGUI());

                    //remove the Bossbar (Bossbar is from the track command)
                    if (args[0].equalsIgnoreCase("clear")) {
                        main.bossbar.getBossbar(bossbarrequest.getRequestTarget(p.getUniqueId())).removeViewer(p);
                    }
                    //Track Command
                    else if (args[0].equalsIgnoreCase("track")) {
                        bossbarrequest.removeRequester(p.getUniqueId());
                        if (args.length > 1) {
                            if (Bukkit.getPlayer(args[1]) == null) {
                                p.sendMessage(main.PLAYERLOCATER_PREFIX + ChatColor.DARK_GRAY + " ◘ " + ChatColor.GRAY + "Dieser Spieler ist nicht online!" + ChatColor.RED + ChatColor.BOLD + "\n/position track <player-name>");
                            } else {
                                if (!main.bossbar.getBossbarList().contains(Bukkit.getPlayer(args[1]).getUniqueId())) {
                                    main.bossbar.createBossbar(Bukkit.getPlayer(args[1]).getUniqueId());
                                }
                                bossbarrequest.setRequester(p.getUniqueId(), Bukkit.getPlayer(args[1]).getUniqueId());
                            }
                        }
                        //Share Command
                    } else if (args[0].equalsIgnoreCase("share")) {
                        if (args.length > 1) {
                            String positionname = args[1];
                            YamlConfiguration pconfig = YamlConfiguration.loadConfiguration(getPositionConfig.getPlayerConfig(p));
                            if (pconfig.contains("positions." + positionname)) {
                                messigeTransform.TransformToChatPublic(pconfig.getLocation("positions." + positionname), positionname + " " + ChatColor.GRAY + p.getName());
                            }
                        } else {
                            PositionBrodcast positionBrodcast = new PositionBrodcast(main, p);
                        }
                    }
                    //Save Command
                    else if (args[0].equalsIgnoreCase("save")) {
                        if (args.length == 1) {
                            p.sendMessage(main.PLAYERLOCATER_PREFIX + ChatColor.DARK_GRAY + " ◘ " + ChatColor.GRAY + "Bitte gebe etwas ein!" + ChatColor.RED + ChatColor.BOLD + "\n/position save <Name der position>");
                        } else {
                            if (positions.contains("positions." + args[1])) {
                                p.sendMessage(main.PLAYERLOCATER_PREFIX + ChatColor.DARK_GRAY + " ◘ " + ChatColor.GRAY + "Diese Position ist schon abgespeichert. Bitte gebe etwas anderes ein!" + ChatColor.RED + ChatColor.BOLD + "\n/position save <Name der position>");
                            } else {
                                main.positionManager.newPosition(p.getLocation(), p, args[1]);
                                p.sendMessage(main.PLAYERLOCATER_PREFIX + ChatColor.DARK_GRAY + " ◘ " + ChatColor.GRAY + "Die Position " + ChatColor.GREEN.toString() + ChatColor.BOLD + args[1] + ChatColor.GRAY + " wurde erfolgreich abgespeichert.");
                            }
                        }
                        //Debug Command
                    } else if (args[0].equalsIgnoreCase("debug")) {
                        p.sendMessage(
                                ChatColor.GOLD + "§lDEBUG"
                                        + "\n" + ChatColor.GOLD + "Actionbarvisibility: §f" + String.valueOf(settings.getActionbarVisibility(p.getUniqueId()))
                                        + "\n" + ChatColor.GOLD + "ActiveWorkers: §f" + Bukkit.getScheduler().getActiveWorkers().size()
                                        + "\n" + ChatColor.GOLD + "PendingTasks: §f" + Bukkit.getScheduler().getPendingTasks().size()
                                        + "\n" + ChatColor.GOLD + "ID'S: §f" + main.ids.get("Actionbar") + " | " + main.ids.get("Bossbar")
                                        + "\n" + ChatColor.GOLD + "Bossbarrequest's: §f" + main.BBrequester.toString()
                                        + "\n" + ChatColor.GOLD + "Actionbarrequest's: §f" + "COMMAND: debug" + //main.ABrequester.toString()
                                ChatHeadAPI.getInstance().getHeadAsString(p.getUniqueId(), true, ChatHeadAPI.defaultSource)
                        );
                    }
                    //Settings Command
                    else if (args[0].equalsIgnoreCase("settings")) {
                        if (args.length == 1) {
                            p.sendMessage(main.PLAYERLOCATER_PREFIX + ChatColor.DARK_GRAY + " ◘ " + ChatColor.GRAY + "Bitte gebe etwas ein!" + ChatColor.RED + ChatColor.BOLD + "\n/position settings <actionbar/color/...>");
                        } else if (args[1].equalsIgnoreCase("actionbar")) {
                            if (args.length == 2) {
                                p.sendMessage(main.PLAYERLOCATER_PREFIX + ChatColor.DARK_GRAY + " ◘ " + ChatColor.GRAY + "Bitte gebe etwas ein!" + ChatColor.RED + ChatColor.BOLD + "\n/position settings actionbar <true/false>");
                            } else {
                                Boolean b = Boolean.valueOf(args[2]);
                                settings.setActionbarVisibility(p, b);
                            }
                        } else if (args[1].equalsIgnoreCase("color")) {
                            if (args.length <= 2) {
                                p.sendMessage(main.PLAYERLOCATER_PREFIX + ChatColor.DARK_GRAY + " ◘ " + ChatColor.GRAY + "Bitte gebe etwas ein!" + ChatColor.RED + ChatColor.BOLD + "\n/position settings color <color>");
                            } else {
                                try {
                                    ChatColor color = ChatColor.valueOf(args[2]);
                                    settings.setColor(p.getUniqueId(), color);
                                    p.sendMessage(main.PLAYERLOCATER_PREFIX + ChatColor.DARK_GRAY + " ◘ " + ChatColor.GRAY + "Du hast erfolgreich deine Lieblingsfarbe auf" + color + ChatColor.BOLD + " " + color.name() + " " + ChatColor.GRAY + "gesetzt");
                                } catch (Exception e) {
                                    p.sendMessage(main.PLAYERLOCATER_PREFIX + ChatColor.DARK_GRAY + " ◘ " + ChatColor.GRAY + "Bitte gebe etwas ein!" + ChatColor.RED + ChatColor.BOLD + "\n/position settings color <color>");
                                }
                            }
                        }
                        //Get Command
                    } else if (args[0].equalsIgnoreCase("get")) {
                        if (main.getConfig().getBoolean("position.get")) {
                            if (args.length < 3) {
                                p.sendMessage(main.PLAYERLOCATER_PREFIX + ChatColor.DARK_GRAY + " ◘ " + ChatColor.GRAY + "Bitte gebe etwas ein!" + ChatColor.RED + ChatColor.BOLD + "\n/position get <player/pos> <pos-name/player-name>");
                            } else {
                                if (args[1].equalsIgnoreCase("player")) {
                                    if (Bukkit.getPlayer(args[2]) == null) {
                                        p.sendMessage(main.PLAYERLOCATER_PREFIX + ChatColor.DARK_GRAY + " ◘ " + ChatColor.GRAY + "Dieser Spieler ist nicht online!" + ChatColor.RED + ChatColor.BOLD + "\n/position get player <player-name>");
                                    } else {
                                        PositionGetter positionGetter = new PositionGetter(p, args, 2);
                                    }
                                } else if (args[1].equalsIgnoreCase("pos")) {
                                    if (positions.contains("positions." + args[2])) {
                                        Location location = main.positionManager.getPosition(p, args[2]);
                                        transform.TransformToChatPrivate(location, p, args[2]);

                                        actionbarrequest.removeRequester(p.getUniqueId());
                                        actionbarrequest.setRequester(p.getUniqueId(), main.positionManager.getPosition(p, args[2]));
                                    } else {
                                        p.sendMessage(main.PLAYERLOCATER_PREFIX + ChatColor.DARK_GRAY + " ◘ " + ChatColor.GRAY + "Diese Position wurde noch nicht eingespeichert!" + ChatColor.RED + ChatColor.BOLD + "\n/position save " + args[2]);
                                    }
                                }
                            }
                        } else {
                            p.sendMessage(main.PLAYERLOCATER_PREFIX + ChatColor.DARK_GRAY + " ◘ " + ChatColor.GRAY + "Diese Funktion wurde" + ChatColor.RED + ChatColor.BOLD + " deaktiviert!");
                        }

                        //Help Command
                    } else if (args[0].equalsIgnoreCase("help")) {
                        p.sendMessage(main.PLAYERLOCATER_PREFIX + ChatColor.DARK_GRAY + " ◘ " + ChatColor.GRAY + "Comming soon...");
                    } else if (args[0].equalsIgnoreCase("remove")) {
                        if (args.length > 1) {
                            String error = main.PLAYERLOCATER_PREFIX + ChatColor.DARK_GRAY + " ◘ " + ChatColor.GRAY + "Diese Position wurde noch nicht eingespeichert!" + ChatColor.RED + ChatColor.BOLD + "\n/position save " + args[1];
                            if (main.positionManager.removePosition(p, args[1], error)) {
                                p.sendMessage(main.PLAYERLOCATER_PREFIX + ChatColor.DARK_GRAY + " ◘ " + ChatColor.GRAY + "Die Position " + ChatColor.GREEN.toString() + ChatColor.BOLD + args[1] + ChatColor.GRAY + " wurde erfolgreich gelöscht.");
                            }
                        } else {
                            p.sendMessage(main.PLAYERLOCATER_PREFIX + ChatColor.DARK_GRAY + " ◘ " + ChatColor.GRAY + "Bitte gebe eine vorhandene Position ein!" + ChatColor.RED + ChatColor.BOLD + "\n/position remove <position>");
                        }
                        //Group Command
                    }

                    //----------------------------------------GROUP----------------COMMAND

                    else if (args[0].equalsIgnoreCase("group")) {
                        GroupManager groupManager = main.getGroupManager();

                        if (args[1].equalsIgnoreCase("create")) {
                            if (args.length >= 3) {
                                String groupname = args[2];
                                try {
                                    groupManager.addGroup(groupname);
                                    groupManager.addPlayer(groupname, p);
                                    p.sendMessage(main.languageManager.getMessage("group_created").replace("%group%", groupname));
                                } catch (DuplicateGroupException e) {
                                    p.sendMessage(main.languageManager.getMessage("group_already_exists").replace("%group%", groupname));
                                    return true;
                                } catch (IOException e) {
                                    p.sendMessage(main.languageManager.getMessage("error_saving_group").replace("%group%", groupname));
                                    return true;
                                } catch (GroupNotFoundException e) {
                                    p.sendMessage(main.languageManager.getMessage("group_not_found").replace("%group%", groupname));
                                    return true;
                                }
                            }
                        }

                        else if (args[1].equalsIgnoreCase("invite")) {
                            if (args.length <= 3) {
                                return true;
                            }

                            Player target = Bukkit.getPlayer(args[3]);

                            if (target == null || !target.isOnline()) {
                                p.sendMessage(main.PLAYERLOCATER_PREFIX + ChatColor.DARK_GRAY + " ◘ " + ChatColor.RED + "Dieser §lSpieler§r§c ist nicht auf dem §lServer!");
                                return true;
                            }

                            try {
                                if (!groupManager.getPlayers(args[2]).contains(p.getUniqueId())) {
                                    p.sendMessage(main.PLAYERLOCATER_PREFIX + ChatColor.DARK_GRAY + " ◘ " + ChatColor.RED + "Du kannst keinen zu einer Gruppe einladen wenn du nicht selbst in dieser bist!");
                                    return true;
                                }

                                if (groupManager.getPlayers(args[2]).contains(target.getUniqueId())) {
                                    p.sendMessage(main.PLAYERLOCATER_PREFIX + ChatColor.DARK_GRAY + " ◘ " + ChatColor.RED + "Dieser §lSpieler§r§c ist bereits in dieser Gruppe!");
                                    return true;
                                }
                            } catch (GroupNotFoundException e) {
                                p.sendMessage(main.languageManager.getMessage("group_not_found").replace("%group%", args[2]));
                                return true;
                            }

                            InviteManager invite = new InviteManager(p, target);

                            if (main.invites.asMap().containsKey(invite.toString())) {
                                p.sendMessage(main.PLAYERLOCATER_PREFIX + ChatColor.DARK_GRAY + " ◘ " + ChatColor.RED + "Dieser §lSpieler§r§c wurde bereits von dir eingeladen!");
                                return true;
                            }

                            TextComponent inviteMessage = new TextComponent("§7 Du hast §l60sek§r§7 Zeit um zu §lAkzeptieren.");
                            TextComponent click = new TextComponent("§a[Klick]");
                            click.setHoverEvent(new HoverEvent(HoverEvent.Action.SHOW_TEXT, new Text(ChatColor.GREEN + "Klicke um die Einladung anzunehmen.")));
                            click.setClickEvent(new ClickEvent(ClickEvent.Action.RUN_COMMAND, "/position group accept " + p.getName()));
                            inviteMessage.addExtra(click);

                            main.invites.put(invite.toString(), args[2]);

                            target.sendMessage(main.PLAYERLOCATER_PREFIX + ChatColor.DARK_GRAY + " ◘ " + ChatColor.GRAY + "Du wurdest zur Gruppe von §l" + p.getName() + "§r§7 eingeladen");
                            target.spigot().sendMessage(inviteMessage);
                        }

                        else if (args[1].equalsIgnoreCase("leave")) {
                            if (args.length <= 2) {
                                p.sendMessage(main.PLAYERLOCATER_PREFIX + ChatColor.DARK_GRAY + " ◘ " + ChatColor.RED + "Falsche Benutzung! /position group leave <Group-ID>");
                                return true;
                            }

                            try {
                                //Check if the group exists, when not the GroupNotFoundException is thrown in "getPlayers"
                                if (!groupManager.getPlayers(args[2]).contains(p.getUniqueId())) {
                                    p.sendMessage(main.PLAYERLOCATER_PREFIX + ChatColor.DARK_GRAY + " ◘ " + ChatColor.RED + "Du bist nicht in dieser Gruppe!");
                                    return true;
                                }
                                groupManager.removePlayer(args[2], p);
                            } catch (GroupNotFoundException e) {
                                p.sendMessage(main.PLAYERLOCATER_PREFIX + ChatColor.DARK_GRAY + " ◘ " + ChatColor.RED + "Diese Gruppen-ID existiert nicht!");
                                return true;
                            } catch (IOException e) {
                                p.sendMessage(main.languageManager.getMessage("error_saving_group").replace("%group%", args [2]));
                                return true;
                            }
                        }

                        else if (args[1].equalsIgnoreCase("remove")) {
                            if (args.length <= 1) {
                                p.sendMessage("");
                                return true;
                            }

                            try {
                                groupManager.removeGroup(args[2]);
                            } catch (GroupNotFoundException e) {
                                p.sendMessage(main.languageManager.getMessage("group_not_found").replace("%group%", args[2]));
                                return true;
                            } catch (IOException e) {
                                p.sendMessage(main.languageManager.getMessage("error_saving_group").replace("%group%", args[2]));
                                return true;
                            }

                        }

                        else if (args[1].equalsIgnoreCase("accept")) {
                            if (args.length <= 2) {
                                p.sendMessage(main.PLAYERLOCATER_PREFIX + ChatColor.DARK_GRAY + " ◘ " + ChatColor.RED + "Falsche Benutzung! /position group accept <Player>");
                                return true;
                            }

                            if (Bukkit.getPlayer(args[2]) == null) {
                                p.sendMessage(main.PLAYERLOCATER_PREFIX + ChatColor.DARK_GRAY + " ◘ " + ChatColor.RED + "Dieser Spieler ist nicht Online! /position group accept <Player>");
                                return true;
                            }

                            InviteManager invite = new InviteManager(Bukkit.getPlayer(args[2]), p);

                            if (!main.invites.asMap().containsKey(invite.toString())) {
                                p.sendMessage(main.PLAYERLOCATER_PREFIX + ChatColor.DARK_GRAY + " ◘ " + ChatColor.RED + "Dieser Spieler hat dich nicht eingeladen!");
                                return true;
                            }

                            String name = main.invites.asMap().get(invite.toString());

                            try {
                                if (groupManager.getPlayers(name).contains(p.getUniqueId())) {
                                    p.sendMessage(main.PLAYERLOCATER_PREFIX + ChatColor.DARK_GRAY + " ◘ " + ChatColor.RED + "Du bist bereits in dieser Gruppe!");
                                    return true;
                                }

                                groupManager.addPlayer(name, p);
                            } catch (GroupNotFoundException e) {
                                p.sendMessage(main.languageManager.getMessage("group_not_found").replace("%group%", args[2]));
                                return true;
                            } catch (IOException e) {
                                p.sendMessage(main.languageManager.getMessage("error_saving_group").replace("%group%", name));
                                return true;
                            }

                            p.sendMessage(main.PLAYERLOCATER_PREFIX + ChatColor.DARK_GRAY + " ◘ " + ChatColor.GREEN + "Du bist der Gruppe von §l§a" + invite.getSender().getName() + "§r§a beigetreten");
                            main.invites.asMap().remove(invite.toString());
                        }

                    } else if (args[0].equals("reload")) {
                        main.reloadConfig();
                        main.languageManager.reloadLanguage();
                        p.sendMessage(main.languageManager.getMessage("reload_succes"));
                    }
                } else {
                    p.sendMessage(main.PLAYERLOCATER_PREFIX + ChatColor.DARK_GRAY + " ◘ " + ChatColor.GRAY + "Bitte gebe etwas ein!" + ChatColor.RED + ChatColor.BOLD + "\n/position <save/get/...>");
                }
            }
        }
        return true;
    }
}