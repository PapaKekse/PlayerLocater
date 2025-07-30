package org.playerlocater.utils;

import org.bukkit.Bukkit;
import org.bukkit.ChatColor;
import org.bukkit.Location;
import org.bukkit.entity.Player;


public class PositionMessageTransformer {
    Translater translater = new Translater();

    int X1p;
    int Y1p;
    int Z1p;

    int X1;
    int Y1;
    int Z1;

    public void TransformToChatPublic(Location location, String sender) {
        double X = location.getX();
        double Y = location.getY();
        double Z = location.getZ();

        X1 = (int) X;
        Y1 = (int) Y;
        Z1 = (int) Z;

        String X2 = String.valueOf(X1);
        String Y2 = String.valueOf(Y1);
        String Z2 = String.valueOf(Z1);

        Bukkit.broadcastMessage(" ");
        Bukkit.broadcastMessage(net.md_5.bungee.api.ChatColor.of("#1277FF") + sender + ChatColor.RESET + "'s position ist : ");
        Bukkit.broadcastMessage(translater.translate("#09c1fb") + ChatColor.BOLD + " X " + ChatColor.RESET + X1);
        Bukkit.broadcastMessage(translater.translate("#8361f0") + ChatColor.BOLD + " Y " + ChatColor.RESET + Y1);
        Bukkit.broadcastMessage(translater.translate("#fd00e4") + ChatColor.BOLD + " Z " + ChatColor.RESET + Z1);
    }

    public void TransformToChatPrivate(Location location, Player recipiens, String sender) {
        double X = location.getX();
        double Y = location.getY();
        double Z = location.getZ();

        X1p = (int) X;
        Y1p = (int) Y;
        Z1p = (int) Z;

        String X2 = String.valueOf(X1p);
        String Y2 = String.valueOf(Y1p);
        String Z2 = String.valueOf(Z1p);

        recipiens.sendMessage(" ");
        recipiens.sendMessage(ChatColor.GRAY + "[P] " + net.md_5.bungee.api.ChatColor.of("#1277FF") + sender + ChatColor.RESET + "'s position ist : ");
        recipiens.sendMessage(translater.translate("#09c1fb") + ChatColor.BOLD + " X " + ChatColor.RESET + X1p);
        recipiens.sendMessage(translater.translate("#8361f0") + ChatColor.BOLD + " Y " + ChatColor.RESET + Y1p);
        recipiens.sendMessage(translater.translate("#fd00e4") + ChatColor.BOLD + " Z " + ChatColor.RESET + Z1p);
    }

    public static String transformToBar(Location location, ChatColor color, ChatColor boldColor) {
        return (boldColor.toString() + ChatColor.BOLD + "X " + color + location.getBlockX() + " " + boldColor + ChatColor.BOLD + "Y " + color + location.getBlockY() + " " + boldColor + ChatColor.BOLD + "Z " + color +  location.getBlockZ());
    }

    public int getprivateX() {
        return X1p;
    }

    public int getprivateY() {
        return Y1p;
    }

    public int getprivateZ() {
        return Z1p;
    }

    public int getpublicX() {
        return X1;
    }

    public int getpublicY() {
        return Y1;
    }

    public int getpublicZ() {
        return Z1;
    }

}
