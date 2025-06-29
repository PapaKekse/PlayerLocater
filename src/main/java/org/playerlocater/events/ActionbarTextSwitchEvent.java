package org.playerlocater.events;

import org.bukkit.entity.Player;
import org.bukkit.event.Cancellable;
import org.bukkit.event.Event;
import org.bukkit.event.HandlerList;

public class ActionbarTextSwitchEvent extends Event implements Cancellable {

    private boolean isCancelled;
    private String message;
    private Player player;

    @Override
    public boolean isCancelled() {
        return isCancelled();
    }

    @Override
    public void setCancelled(boolean cancel) {
        this.isCancelled = cancel;
    }

    public ActionbarTextSwitchEvent(String message, Player player) {
        this.message = message;
        this.player = player;
    }

    private static HandlerList HANDLERS_LIST = new HandlerList();

    @Override
    public HandlerList getHandlers() {
        return HANDLERS_LIST;
    }

    public static HandlerList getHandlerList() {
        return HANDLERS_LIST;
    }

    public String getMessage() {
        return message;
    }

    public Player getPlayer() {
        return player;
    }

}
