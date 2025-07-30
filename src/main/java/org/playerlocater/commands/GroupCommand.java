package org.playerlocater.commands;

import dev.jorel.commandapi.CommandAPICommand;
import dev.jorel.commandapi.arguments.PlayerArgument;
import dev.jorel.commandapi.arguments.StringArgument;
import net.md_5.bungee.api.chat.ClickEvent;
import net.md_5.bungee.api.chat.HoverEvent;
import net.md_5.bungee.api.chat.TextComponent;
import net.md_5.bungee.api.chat.hover.content.Text;
import org.bukkit.ChatColor;
import org.bukkit.entity.Player;
import org.playerlocater.Main;
import org.playerlocater.groups.GroupManager;
import org.playerlocater.groups.Invite;
import org.playerlocater.groups.exceptions.DuplicateGroupException;
import org.playerlocater.groups.exceptions.GroupNotFoundException;
import org.playerlocater.language.LanguageManager;

import java.io.IOException;
import java.util.Map;

public class GroupCommand {
    public static CommandAPICommand getCommand() {
        Main main = Main.getInstance();
        GroupManager groupManager = main.getGroupManager();
        LanguageManager languageManager = main.getLanguageManager();

        return new CommandAPICommand("group")
                .withSubcommand(
                        new CommandAPICommand("create")
                                .withArguments(new StringArgument("group"))
                                .executesPlayer((sender, args) -> {
                                    String groupName = (String) args.get("group");
                                    try {
                                        groupManager.addGroup(groupName);
                                        groupManager.addPlayer(groupName, sender);
                                        sender.sendMessage(main.PLAYERLOCATER_PREFIX + ChatColor.DARK_GRAY + " ◘ " + languageManager.getMessage("command.group.create.group_created").replace("%group%", groupName));
                                    } catch (DuplicateGroupException e) {
                                        sender.sendMessage(main.PLAYERLOCATER_PREFIX + ChatColor.DARK_GRAY + " ◘ " + languageManager.getMessage("command.group.group_already_exists").replace("%group%", groupName));
                                    } catch (IOException e) {
                                        sender.sendMessage(main.PLAYERLOCATER_PREFIX + ChatColor.DARK_GRAY + " ◘ " + languageManager.getMessage("command.group.error_saving_group").replace("%group%", groupName));
                                    } catch (GroupNotFoundException e) {
                                        sender.sendMessage(main.PLAYERLOCATER_PREFIX + ChatColor.DARK_GRAY + " ◘ " + languageManager.getMessage("command.group.group_not_found").replace("%group%", groupName));
                                    }
                                })
                )
                .withSubcommand(
                        new CommandAPICommand("invite")
                                .withArguments(new StringArgument("group"))
                                .withArguments(new PlayerArgument("player"))
                                .executesPlayer((sender, args) -> {
                                    Player target = (Player) args.get("player");
                                    String groupName = (String) args.get("group");

                                    if (target == null || !target.isOnline()) {
                                        sender.sendMessage(main.PLAYERLOCATER_PREFIX + ChatColor.DARK_GRAY + " ◘ " + languageManager.getMessage("command.group.invite.player_not_online"));
                                        return;
                                    }

                                    try {
                                        if (!groupManager.getPlayers(groupName).contains(sender.getUniqueId())) {
                                            sender.sendMessage(main.PLAYERLOCATER_PREFIX + ChatColor.DARK_GRAY + " ◘ " + languageManager.getMessage("command.group.invite.failed_not_in_group"));
                                            return;
                                        }

                                        if (groupManager.getPlayers(groupName).contains(target.getUniqueId())) {
                                            sender.sendMessage(main.PLAYERLOCATER_PREFIX + ChatColor.DARK_GRAY + " ◘ " + languageManager.getMessage("command.group.invite.player_already_in_group"));
                                            return;
                                        }
                                    } catch (GroupNotFoundException e) {
                                        sender.sendMessage(main.PLAYERLOCATER_PREFIX + ChatColor.DARK_GRAY + " ◘ " + languageManager.getMessage("group_not_found").replace("%group%", groupName));
                                        return;
                                    }

                                    Invite invite = new Invite(sender, target);

                                    if (groupManager.getInvites().asMap().containsKey(invite.toString())) {
                                        sender.sendMessage(main.PLAYERLOCATER_PREFIX + ChatColor.DARK_GRAY + " ◘ " + languageManager.getMessage("command.group.invite.player_already_invited"));
                                        return;
                                    }

                                    TextComponent inviteMessage = new TextComponent(languageManager.getMessage("group.invite.message.header"));
                                    TextComponent click = new TextComponent(languageManager.getMessage("group.invite.message.click"));
                                    click.setHoverEvent(new HoverEvent(HoverEvent.Action.SHOW_TEXT, new Text(languageManager.getMessage("group.invite.message.hover"))));
                                    click.setClickEvent(new ClickEvent(ClickEvent.Action.RUN_COMMAND, "/position group accept " + sender.getName()));
                                    inviteMessage.addExtra(click);

                                    groupManager.addInvite(invite, groupName);

                                    target.sendMessage(main.PLAYERLOCATER_PREFIX + ChatColor.DARK_GRAY + " ◘ " + languageManager.getMessage("group.invite.message.received").replace("%player-name%", sender.getName()));
                                    target.spigot().sendMessage(inviteMessage);
                                })
                )
                .withSubcommand(
                        new CommandAPICommand("leave")
                                .withArguments(new StringArgument("group"))
                                .executesPlayer((sender, args) -> {
                                    String groupName = (String) args.get("group");

                                    try {
                                        //Check if the group exists, when not the GroupNotFoundException is thrown in "getPlayers"
                                        if (!groupManager.getPlayers(groupName).contains(sender.getUniqueId())) {
                                            sender.sendMessage(main.PLAYERLOCATER_PREFIX + ChatColor.DARK_GRAY + " ◘ " + languageManager.getMessage("command.group.leave.not_in_group"));
                                            return;
                                        }
                                        groupManager.removePlayer(groupName, sender);
                                    } catch (GroupNotFoundException e) {
                                        sender.sendMessage(main.PLAYERLOCATER_PREFIX + ChatColor.DARK_GRAY + " ◘ " + languageManager.getMessage("command.group.group_not_found").replace("%group%", groupName));
                                    } catch (IOException e) {
                                        sender.sendMessage(main.PLAYERLOCATER_PREFIX + ChatColor.DARK_GRAY + " ◘ " + languageManager.getMessage("error_saving_group").replace("%group%", groupName));
                                    }
                                })
                )
                .withSubcommand(
                        new CommandAPICommand("remove")
                                .withArguments(new StringArgument("group"))
                                .executesPlayer((sender, args) -> {
                                    String groupName = (String) args.get("group");

                                    try {
                                        groupManager.removeGroup(groupName);
                                        sender.sendMessage(main.PLAYERLOCATER_PREFIX + ChatColor.DARK_GRAY + " ◘ " + languageManager.getMessage("command.group.remove.success").replace("%group%", groupName));
                                    } catch (GroupNotFoundException e) {
                                        sender.sendMessage(main.PLAYERLOCATER_PREFIX + ChatColor.DARK_GRAY + " ◘ " + languageManager.getMessage("group_not_found").replace("%group%", groupName));
                                    } catch (IOException e) {
                                        sender.sendMessage(main.PLAYERLOCATER_PREFIX + ChatColor.DARK_GRAY + " ◘ " + languageManager.getMessage("error_saving_group").replace("%group%", groupName));
                                    }
                                })
                )
                .withSubcommand(
                        new CommandAPICommand("accept")
                                .withArguments(new PlayerArgument("player"))
                                .executesPlayer((sender, args) -> {
                                    Map<Invite, String> invites = groupManager.getInvites().asMap();

                                    Player target = (Player) args.get("player");

                                    if (target == null) {
                                        sender.sendMessage(main.PLAYERLOCATER_PREFIX + ChatColor.DARK_GRAY + " ◘ " + languageManager.getMessage("command.group.accept.player_not_online"));
                                        return;
                                    }

                                    Invite invite = new Invite(target, sender);

                                    if (!invites.containsKey(invite)) {
                                        sender.sendMessage(main.PLAYERLOCATER_PREFIX + ChatColor.DARK_GRAY + " ◘ " + languageManager.getMessage("command.group.accept.no_invitation_from_player"));
                                        return;
                                    }

                                    String name = invites.get(invite);

                                    try {
                                        if (groupManager.getPlayers(name).contains(sender.getUniqueId())) {
                                            sender.sendMessage(main.PLAYERLOCATER_PREFIX + ChatColor.DARK_GRAY + " ◘ " + languageManager.getMessage("command.group.accept.already_in_group:"));
                                            return;
                                        }

                                        groupManager.addPlayer(name, sender);
                                    } catch (GroupNotFoundException e) {
                                        sender.sendMessage(main.PLAYERLOCATER_PREFIX + ChatColor.DARK_GRAY + " ◘ " + languageManager.getMessage("group_not_found").replace("%group%", name));
                                        return;
                                    } catch (IOException e) {
                                        sender.sendMessage(main.PLAYERLOCATER_PREFIX + ChatColor.DARK_GRAY + " ◘ " + languageManager.getMessage("error_saving_group").replace("%group%", name));
                                        return;
                                    }

                                    sender.sendMessage(main.PLAYERLOCATER_PREFIX + ChatColor.DARK_GRAY + " ◘ " + languageManager.getMessage("command.group.accept.joined_the_group").replace("%player-name%", target.getName()));
                                    invites.remove(invite.toString());
                                })
                )
                ;
    }
}
