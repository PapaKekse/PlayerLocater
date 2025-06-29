package org.playerlocater.schedules;

import net.md_5.bungee.api.ChatMessageType;
import net.md_5.bungee.api.chat.TextComponent;
import org.bukkit.Bukkit;
import org.bukkit.entity.Player;
import org.bukkit.scheduler.BukkitScheduler;
import org.playerlocater.Main;
import org.playerlocater.display.ShareDisplay;
import org.playerlocater.groups.GroupManager;
import org.playerlocater.groups.exceptions.GroupNotFoundException;
import org.playerlocater.utils.*;

import java.util.HashMap;
import java.util.UUID;

public class ShareBrodcastScheduler {
  private Main main;
  private Settings settings;
  private PositionMessigeTransform transform;
  private Translater translater = new Translater();
  public int taskid;
  private Actionbarrequest request;

  private HashMap<UUID, ShareDisplay> shareDisplays = new HashMap<>(); // all ShareDisplays

    public ShareBrodcastScheduler(Main main) {
        this.main = main;
        settings = new Settings(this.main);
        transform = new PositionMessigeTransform();
        request = new Actionbarrequest(main);
    }

  public void start() {
        GroupManager groupManager = main.getGroupManager();
        BukkitScheduler scheduler = Bukkit.getServer().getScheduler();
        taskid = scheduler.scheduleSyncRepeatingTask(main, new Runnable() {
          @Override
          public void run() {
              //----------
              //PUBLIC SHARE
              //----------------------------------------------------------------
              main.ShareBrodcastRequester.forEach(player -> {
                  String group_code = "";
                  // try {
                  //     if (groupManager.getPlayerGroup(Bukkit.getPlayer(player)) != null) { //check if the player is in a group
                  //         group_code = groupManager.getPlayerGroup(Bukkit.getPlayer(player)); //get the group_code
                  //         new ShareDisplay(groupManager.getPlayers(group_code), main.ShareBrodcastPosition.get(player)); //create new ShareDisplay
                  //     } else {
                  //         new ShareDisplay(groupManager.getPlayers(group_code), main.ShareBrodcastPosition.get(player));
                  //     }
                  // } catch (GroupNotFoundException e) {
                  //     Bukkit.getLogger().warning(e.toString());
                  // }
              });

              //----------
              //PRIVAT SHARE
              //----------------------------------------------------------------




              /*for (Player player : main.ABrequester.) { //go trouh all online Player
                  if (settings.getActionbarVisibility(player.getUniqueId())) { //if the Player activatet the Bossbar
                      //hier: Die Standart position von


                      String message = "";
                      if (request.getRequesters().contains(all.getUniqueId())) {
                          Location position = request.getRequestPosition(all.getUniqueId());

                          double X = position.getX();
                          double Y = position.getY();
                          double Z = position.getZ();

                          int X1 = (int) X;
                          int Y1 = (int) Y;
                          int Z1 = (int) Z;

                          String X2 = String.valueOf(X1);
                          String Y2 = String.valueOf(Y1);
                          String Z2 = String.valueOf(Z1);

                          message = transform.TransformToBar(X2, Y2, Z2, settings.getColor(all.getUniqueId()), ChatColor.WHITE);

                          String requestmessage = transform.TransformToBar(X2, Y2, Z2, settings.getColor(all.getUniqueId()), ChatColor.GRAY);
                          ActionbarMessege(message + ChatColor.DARK_GRAY + " | " + ChatColor.RESET + requestmessage, all);
                      } else {
                          ActionbarMessege(message, all);
                      }

                      //translater.translate("#ffffffTest");

                      //all.setPlayerListFooter("\n" + translater.translate("#0087ffP#017fffo#0376ffs#046effi#0666fft#075effi#0855ffo#0a4dffn #0b45ffv#0d3cffo#0e34ffn")
                      //        + "\n" + net.md_5.bungee.api.ChatColor.RESET + player.getDisplayName()
                      //        + "\n" + "\n" + translater.translate("#f6fb00W#f8e300o#fbca00r#fdb200l#ff9900d")
                      //        + "\n" + net.md_5.bungee.api.ChatColor.RESET + worldname
                      //        + "\n"
                      //);
                  } else {
                      all.setPlayerListFooter("");
                  }
              }*/
          }
      }, 0L, 40L);
      main.ids.put("Actionbar", taskid);
  }

    public void ActionbarMessege(String message, Player player) {
        player.spigot().sendMessage(ChatMessageType.ACTION_BAR, new TextComponent(message));
    }

}
