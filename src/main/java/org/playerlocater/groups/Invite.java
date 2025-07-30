package org.playerlocater.groups;

import org.bukkit.entity.Player;

public class Invite {

    private Player sender;
    private Player receiver;

    public Invite(Player sender, Player receiver) {
        this.sender = sender;
        this.receiver = receiver;
    }

    public Player getSender() {
        return sender;
    }

    public Player getReceiver() {
        return receiver;
    }

    @Override
    public String toString() {
        return (getSender().getUniqueId().toString() + "|" + getReceiver().getUniqueId().toString());
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Invite invite = (Invite) obj;
        return toString().equals(invite.toString());
    }

    @Override
    public int hashCode() {
        return toString().hashCode();
    }
}
