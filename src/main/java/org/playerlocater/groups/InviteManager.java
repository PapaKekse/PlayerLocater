package org.playerlocater.groups;

import org.bukkit.entity.Player;
import org.playerlocater.Main;

public class InviteManager {

    private Player sender;
    private Player receiver;


    public InviteManager(Player sender, Player receiver) {
        this.sender = sender;
        this.receiver = receiver;
    }

    public Player getSender() {
        return sender;
    }

    public Player getReceiver() {
        return receiver;
    }

    public String toString() {
        return (getSender().getUniqueId().toString() + "|" + getReceiver().getUniqueId().toString());
    }


}
