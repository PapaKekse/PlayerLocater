package org.playerlocater.commands;

import net.md_5.bungee.api.chat.ClickEvent;
import net.md_5.bungee.api.chat.HoverEvent;
import net.md_5.bungee.api.chat.TextComponent;
import net.md_5.bungee.api.chat.hover.content.Text;
import net.minso.chathead.API.ChatHeadAPI;
import org.bukkit.Bukkit;
import org.bukkit.ChatColor;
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
import org.playerlocater.language.LanguageManager;
import org.playerlocater.position.PositionManager;
import org.playerlocater.position.exception.PlayerNotFoundException;
import org.playerlocater.position.exception.PositionDuplicateException;
import org.playerlocater.position.exception.PositionNotFoundException;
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
        BossBarRequest bossbarrequest = main.getBossBarRequest();

        LanguageManager languageManager = main.getLanguageManager();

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
                                p.sendMessage(main.PLAYERLOCATER_PREFIX + ChatColor.DARK_GRAY + " ◘ " + languageManager.getMessage("command.track.player_not_online"));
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
                    //Debug Command
                    } else if (args[0].equalsIgnoreCase("debug")) {
                        p.sendMessage(
                                ChatColor.GOLD + "§lDEBUG"
                                        + "\n" + ChatColor.GOLD + "Actionbarvisibility: §f" + String.valueOf(settings.getActionbarVisibility(p.getUniqueId()))
                                        + "\n" + ChatColor.GOLD + "ActiveWorkers: §f" + Bukkit.getScheduler().getActiveWorkers().size()
                                        + "\n" + ChatColor.GOLD + "PendingTasks: §f" + Bukkit.getScheduler().getPendingTasks().size()
                                        + "\n" + ChatColor.GOLD + "ID'S: §f" + main.ids.get("Actionbar") + " | " + main.ids.get("Bossbar")
                                        + "\n" + ChatColor.GOLD + "Bossbarrequest's: §f" + main.getBossBarRequest().getRequesters().toString()
                                        + "\n" + ChatColor.GOLD + "Actionbarrequest's: §f" + "COMMAND: debug" + //main.ABrequester.toString()
                                ChatHeadAPI.getInstance().getHeadAsString(p.getUniqueId(), true, ChatHeadAPI.defaultSource)
                        );
                    }
                    //WAYpoint COMMAND
                    else if (args[0].equalsIgnoreCase("waypoint")) {
                        if (args.length <= 2) {
                            p.sendMessage(main.PLAYERLOCATER_PREFIX + ChatColor.DARK_GRAY + " ◘ " + languageManager.getMessage("command.waypoint.not_enough_arguments"));
                            return false;
                        }

                        PositionManager positionManager = main.getPositionManager();

                        if (args[1].equalsIgnoreCase("save")) {
                            try {
                                if (positionManager.newPosition(p, args[2], p.getLocation())) p.sendMessage(main.PLAYERLOCATER_PREFIX + ChatColor.DARK_GRAY + " ◘ " + languageManager.getMessage("command.waypoint.save.position_saved").replace("%position-name%", args[2]));
                            } catch (IOException e) {
                                p.sendMessage(main.PLAYERLOCATER_PREFIX + ChatColor.DARK_GRAY + " ◘ " + languageManager.getMessage("command.error_occurred"));
                            } catch (PositionDuplicateException e) {
                                p.sendMessage(main.PLAYERLOCATER_PREFIX + ChatColor.DARK_GRAY + " ◘ " + languageManager.getMessage("command.waypoint.save.position_already_saved"));
                            }
                        }
                        else if (args[1].equalsIgnoreCase("get")) {
                            //Coming soon...
                        }
                        else if (args[1].equalsIgnoreCase("remove")) {
                            try {
                                if (positionManager.removePosition(p, args[2])) p.sendMessage(main.PLAYERLOCATER_PREFIX + ChatColor.DARK_GRAY + " ◘ " + languageManager.getMessage("command.waypoint.remove.position_removed").replace("%position-name%", args[2]));
                            } catch (IOException e) {
                                p.sendMessage(main.PLAYERLOCATER_PREFIX + ChatColor.DARK_GRAY + " ◘ " + languageManager.getMessage("command.error_occurred"));
                            } catch (PlayerNotFoundException e) {
                                p.sendMessage(main.PLAYERLOCATER_PREFIX + ChatColor.DARK_GRAY + " ◘ " + languageManager.getMessage("command.waypoint.remove.player_not_found"));
                            } catch (PositionNotFoundException e) {
                                p.sendMessage(main.PLAYERLOCATER_PREFIX + ChatColor.DARK_GRAY + " ◘ " + languageManager.getMessage("command.waypoint.remove.position_not_found"));
                            }
                        }
                    }
                    //Settings Command
                    else if (args[0].equalsIgnoreCase("settings")) {
                        if (args.length == 1) {
                            p.sendMessage(main.PLAYERLOCATER_PREFIX + ChatColor.DARK_GRAY + " ◘ " + languageManager.getMessage("command.settings.not_enough_arguments"));
                        } else if (args[1].equalsIgnoreCase("actionbar")) {
                            if (args.length == 2) {
                                p.sendMessage(main.PLAYERLOCATER_PREFIX + ChatColor.DARK_GRAY + " ◘ " + languageManager.getMessage("command.settings.actionbar.not_enough_arguments"));
                            } else {
                                Boolean b = Boolean.valueOf(args[2]);
                                settings.setActionbarVisibility(p, b);
                            }
                        } else if (args[1].equalsIgnoreCase("color")) {
                            if (args.length <= 2) {
                                p.sendMessage(main.PLAYERLOCATER_PREFIX + ChatColor.DARK_GRAY + " ◘ " + languageManager.getMessage("command.settings.color.not_enough_arguments"));
                            } else {
                                try {
                                    ChatColor color = ChatColor.valueOf(args[2]);
                                    settings.setColor(p.getUniqueId(), color);
                                    p.sendMessage(main.PLAYERLOCATER_PREFIX + ChatColor.DARK_GRAY + " ◘ " + languageManager.getMessage("command.settings.color.set_success").replace("%color%", color.toString()).replace("%color-name%", color.name()));
                                } catch (Exception e) {
                                    p.sendMessage(main.PLAYERLOCATER_PREFIX + ChatColor.DARK_GRAY + " ◘ " + languageManager.getMessage("command.settings.color.not_enough_arguments"));
                                }
                            }
                        }
                    }
                        //Get Command
                   // else if (args[0].equalsIgnoreCase("get")) {
                   //    if (main.getConfig().getBoolean("position.get")) {
                   //        if (args.length < 3) {
                   //            p.sendMessage(main.PLAYERLOCATER_PREFIX + ChatColor.DARK_GRAY + " ◘ " + languageManager.getMessage("command.get.not_enough_arguments"));
                   //        } else {
                   //            if (args[1].equalsIgnoreCase("player")) {
                   //                if (Bukkit.getPlayer(args[2]) == null) {
                   //                    p.sendMessage(main.PLAYERLOCATER_PREFIX + ChatColor.DARK_GRAY + " ◘ " + languageManager.getMessage("command.get.player.player_not_online"));
                   //                } else {
                   //                    PositionGetter positionGetter = new PositionGetter(p, args, 2);
                   //                }
                   //            } else if (args[1].equalsIgnoreCase("pos")) {
                   //                if (positions.contains("positions." + args[2])) {
                   //                    Location location = main.positionManager.getPosition(p, args[2]);
                   //                    transform.TransformToChatPrivate(location, p, args[2]);

                   //                    actionbarrequest.removeRequester(p.getUniqueId());
                   //                    actionbarrequest.setRequester(p.getUniqueId(), main.positionManager.getPosition(p, args[2]));
                   //                } else {
                   //                    p.sendMessage(main.PLAYERLOCATER_PREFIX + ChatColor.DARK_GRAY + " ◘ " + languageManager.getMessage("command.get.pos.position_not_found").replace("%position-name%", args[2]));
                   //                }
                   //            }
                   //        }
                   //    } else {
                   //        p.sendMessage(main.PLAYERLOCATER_PREFIX + ChatColor.DARK_GRAY + " ◘ " + languageManager.getMessage("command.deactivated"));
                   //    }

                   //    //Help Command
                   //} else if (args[0].equalsIgnoreCase("help")) {
                   //     p.sendMessage(main.PLAYERLOCATER_PREFIX + ChatColor.DARK_GRAY + " ◘ " + languageManager.getMessage("command.help"));
                    //}

                    //----------------------------------------GROUP----------------COMMAND

                    else if (args[0].equalsIgnoreCase("group")) {
                        GroupManager groupManager = main.getGroupManager();

                        if (args[1].equalsIgnoreCase("create")) {
                            if (args.length >= 3) {
                                String groupname = args[2];
                                try {
                                    groupManager.addGroup(groupname);
                                    groupManager.addPlayer(groupname, p);
                                    p.sendMessage(main.PLAYERLOCATER_PREFIX + ChatColor.DARK_GRAY + " ◘ " + languageManager.getMessage("command.group.create.group_created").replace("%group%", groupname));
                                } catch (DuplicateGroupException e) {
                                    p.sendMessage(main.PLAYERLOCATER_PREFIX + ChatColor.DARK_GRAY + " ◘ " + languageManager.getMessage("command.group.group_already_exists").replace("%group%", groupname));
                                    return true;
                                } catch (IOException e) {
                                    p.sendMessage(main.PLAYERLOCATER_PREFIX + ChatColor.DARK_GRAY + " ◘ " + languageManager.getMessage("command.group.error_saving_group").replace("%group%", groupname));
                                    return true;
                                } catch (GroupNotFoundException e) {
                                    p.sendMessage(main.PLAYERLOCATER_PREFIX + ChatColor.DARK_GRAY + " ◘ " + languageManager.getMessage("command.group.group_not_found").replace("%group%", groupname));
                                    return true;
                                }
                            }
                        } else if (args[1].equalsIgnoreCase("invite")) {
                            if (args.length <= 3) {
                                return true;
                            }

                            Player target = Bukkit.getPlayer(args[3]);

                            if (target == null || !target.isOnline()) {
                                p.sendMessage(main.PLAYERLOCATER_PREFIX + ChatColor.DARK_GRAY + " ◘ " + languageManager.getMessage("command.group.invite.player_not_online"));
                                return true;
                            }

                            try {
                                if (!groupManager.getPlayers(args[2]).contains(p.getUniqueId())) {
                                    p.sendMessage(main.PLAYERLOCATER_PREFIX + ChatColor.DARK_GRAY + " ◘ " + languageManager.getMessage("command.group.invite.failed_not_in_group"));
                                    return true;
                                }

                                if (groupManager.getPlayers(args[2]).contains(target.getUniqueId())) {
                                    p.sendMessage(main.PLAYERLOCATER_PREFIX + ChatColor.DARK_GRAY + " ◘ " + languageManager.getMessage("command.group.invite.player_already_in_group"));
                                    return true;
                                }
                            } catch (GroupNotFoundException e) {
                                p.sendMessage(main.PLAYERLOCATER_PREFIX + ChatColor.DARK_GRAY + " ◘ " + languageManager.getMessage("group_not_found").replace("%group%", args[2]));
                                return true;
                            }

                            InviteManager invite = new InviteManager(p, target);

                            if (main.invites.asMap().containsKey(invite.toString())) {
                                p.sendMessage(main.PLAYERLOCATER_PREFIX + ChatColor.DARK_GRAY + " ◘ " + languageManager.getMessage("command.group.invite.player_already_invited"));
                                return true;
                            }

                            TextComponent inviteMessage = new TextComponent(languageManager.getMessage("group.invite.message.header"));
                            TextComponent click = new TextComponent(languageManager.getMessage("group.invite.message.click"));
                            click.setHoverEvent(new HoverEvent(HoverEvent.Action.SHOW_TEXT, new Text(languageManager.getMessage("group.invite.message.hover"))));
                            click.setClickEvent(new ClickEvent(ClickEvent.Action.RUN_COMMAND, "/position group accept " + p.getName()));
                            inviteMessage.addExtra(click);

                            main.invites.put(invite.toString(), args[2]);

                            target.sendMessage(main.PLAYERLOCATER_PREFIX + ChatColor.DARK_GRAY + " ◘ " + languageManager.getMessage("group.invite.message.received").replace("%player-name%", p.getName()));
                            target.spigot().sendMessage(inviteMessage);
                        } else if (args[1].equalsIgnoreCase("leave")) {
                            if (args.length <= 2) {
                                p.sendMessage(main.PLAYERLOCATER_PREFIX + ChatColor.DARK_GRAY + " ◘ " + languageManager.getMessage("command.group.leave.not_enough_arguments"));
                                return true;
                            }

                            try {
                                //Check if the group exists, when not the GroupNotFoundException is thrown in "getPlayers"
                                if (!groupManager.getPlayers(args[2]).contains(p.getUniqueId())) {
                                    p.sendMessage(main.PLAYERLOCATER_PREFIX + ChatColor.DARK_GRAY + " ◘ " + languageManager.getMessage("command.group.leave.not_in_group"));
                                    return true;
                                }
                                groupManager.removePlayer(args[2], p);
                            } catch (GroupNotFoundException e) {
                                p.sendMessage(main.PLAYERLOCATER_PREFIX + ChatColor.DARK_GRAY + " ◘ " + languageManager.getMessage("command.group.group_not_found").replace("%group%", args[2]));
                                return true;
                            } catch (IOException e) {
                                p.sendMessage(main.PLAYERLOCATER_PREFIX + ChatColor.DARK_GRAY + " ◘ " + languageManager.getMessage("error_saving_group").replace("%group%", args[2]));
                                return true;
                            }
                        } else if (args[1].equalsIgnoreCase("remove")) {
                            if (args.length <= 1) {
                                p.sendMessage(main.PLAYERLOCATER_PREFIX + ChatColor.DARK_GRAY + " ◘ " + languageManager.getMessage("command.group.remove.not_enough_arguments"));
                                return true;
                            }

                            try {
                                groupManager.removeGroup(args[2]);
                                p.sendMessage(main.PLAYERLOCATER_PREFIX + ChatColor.DARK_GRAY + " ◘ " + languageManager.getMessage("command.group.remove.success").replace("%group%", args[2]));
                            } catch (GroupNotFoundException e) {
                                p.sendMessage(main.PLAYERLOCATER_PREFIX + ChatColor.DARK_GRAY + " ◘ " + languageManager.getMessage("group_not_found").replace("%group%", args[2]));
                                return true;
                            } catch (IOException e) {
                                p.sendMessage(main.PLAYERLOCATER_PREFIX + ChatColor.DARK_GRAY + " ◘ " + languageManager.getMessage("error_saving_group").replace("%group%", args[2]));
                                return true;
                            }

                        } else if (args[1].equalsIgnoreCase("accept")) {
                            if (args.length <= 2) {
                                p.sendMessage(main.PLAYERLOCATER_PREFIX + ChatColor.DARK_GRAY + " ◘ " + languageManager.getMessage("command.group.accept.not_enough_arguments"));
                                return true;
                            }

                            if (Bukkit.getPlayer(args[2]) == null) {
                                p.sendMessage(main.PLAYERLOCATER_PREFIX + ChatColor.DARK_GRAY + " ◘ " + languageManager.getMessage("command.group.accept.player_not_online"));
                                return true;
                            }

                            InviteManager invite = new InviteManager(Bukkit.getPlayer(args[2]), p);

                            if (!main.invites.asMap().containsKey(invite.toString())) {
                                p.sendMessage(main.PLAYERLOCATER_PREFIX + ChatColor.DARK_GRAY + " ◘ " + languageManager.getMessage("command.group.accept.no_invitation_from_player"));
                                return true;
                            }

                            String name = main.invites.asMap().get(invite.toString());

                            try {
                                if (groupManager.getPlayers(name).contains(p.getUniqueId())) {
                                    p.sendMessage(main.PLAYERLOCATER_PREFIX + ChatColor.DARK_GRAY + " ◘ " + languageManager.getMessage("command.group.accept.already_in_group:"));
                                    return true;
                                }

                                groupManager.addPlayer(name, p);
                            } catch (GroupNotFoundException e) {
                                p.sendMessage(main.PLAYERLOCATER_PREFIX + ChatColor.DARK_GRAY + " ◘ " + languageManager.getMessage("group_not_found").replace("%group%", args[2]));
                                return true;
                            } catch (IOException e) {
                                p.sendMessage(main.PLAYERLOCATER_PREFIX + ChatColor.DARK_GRAY + " ◘ " + languageManager.getMessage("error_saving_group").replace("%group%", name));
                                return true;
                            }

                            p.sendMessage(main.PLAYERLOCATER_PREFIX + ChatColor.DARK_GRAY + " ◘ " + languageManager.getMessage("command.group.accept.joined_the_group"));
                            main.invites.asMap().remove(invite.toString());


                        } else if (args[0].equals("reload")) {
                            main.reloadConfig();
                            languageManager.reloadLanguage();
                            p.sendMessage(main.PLAYERLOCATER_PREFIX + ChatColor.DARK_GRAY + " ◘ " + languageManager.getMessage("command.reload.reload_success"));
                        }
                    }
                } else {
                    p.sendMessage(main.PLAYERLOCATER_PREFIX + ChatColor.DARK_GRAY + " ◘ " + languageManager.getMessage("command.not_enough_arguments"));
                }
            }
        }
        return true;
    }
}