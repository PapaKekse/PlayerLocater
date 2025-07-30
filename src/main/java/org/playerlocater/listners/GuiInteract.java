package org.playerlocater.listners;

import net.md_5.bungee.api.ChatColor;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.inventory.InventoryClickEvent;
import org.playerlocater.commands.PositionBrodcast;
import org.playerlocater.position.exception.PositionDuplicateException;
import org.playerlocater.utils.Inventorys.GetterPlayer;
import org.playerlocater.utils.Inventorys.GetterPositions;
import org.playerlocater.utils.Inventorys.MainGUI;
import org.playerlocater.utils.PositionMessageTransformer;
import org.playerlocater.utils.GetPositionConfig;
import org.playerlocater.position.PositionManager;
import org.playerlocater.Main;

import java.io.IOException;

public class GuiInteract implements Listener {

    Main main;
    PositionManager positionManager;

    public GuiInteract(Main main) {
        this.main = main;
        positionManager = main.getPositionManager();
    }

    @EventHandler
    public void MainGuiClick(InventoryClickEvent e) {
        MainGUI mainGUI = new MainGUI(main);

        if (ChatColor.translateAlternateColorCodes('&', e.getView().getTitle()).equals(main.PLAYERLOCATER_PREFIX + org.bukkit.ChatColor.DARK_GRAY + " | " + org.bukkit.ChatColor.GRAY + "Menu") && e.getCurrentItem() != null) {
            e.setCancelled(true);

            Player p = (Player) e.getWhoClicked();

            switch (e.getRawSlot()) {
                case 0:
                    break;
                case 20: // Getter
                    p.openInventory(mainGUI.Getter());
                    return;
                case 22: //Saver
                    p.openInventory(mainGUI.Saver());
                    return;
                case 24: //sharer
                    PositionBrodcast positionBrodcast = new PositionBrodcast(main, p);
                    break;
                default:
                    return;
            }

            p.closeInventory();
        }
    }

    @EventHandler
    public void GetterGuiClick(InventoryClickEvent e) {
        MainGUI mainGUI = new MainGUI(main);
        GetterPositions getPlayerMenu = new GetterPositions(main);
        GetterPlayer getterPlayer = new GetterPlayer(main);

        if (ChatColor.translateAlternateColorCodes('&', e.getView().getTitle()).equals(main.PLAYERLOCATER_PREFIX + org.bukkit.ChatColor.DARK_GRAY + " | " + org.bukkit.ChatColor.GRAY + "Getter") && e.getCurrentItem() != null) {
            e.setCancelled(true);
            Player p = (Player) e.getWhoClicked();

            switch (e.getRawSlot()) {
                case 0:
                    break;
                case 11: // Player
                    p.openInventory(getterPlayer.getMenu().get(0));
                    return;
                case 15: //Positions
                    p.openInventory(getPlayerMenu.getMenu(p).get(0));
                    return;
                case 18: //Back
                    p.openInventory(mainGUI.MainGUI());
                    return;
                default:
                    return;
            }

            p.closeInventory();
        }
    }

    @EventHandler
    public void PositionGuiGetterClick(InventoryClickEvent e) {
      // MainGUI mainGUI = new MainGUI(main);
      // GetPositionConfig getPositions = new GetPositionConfig(main);
      // PositionSavetter positionSavetter = new PositionSavetter(main);
      // PositionMessigeTransform messigeTransformer = new PositionMessigeTransform();

      // if (ChatColor.translateAlternateColorCodes('&', e.getView().getTitle()).equals(main.PLAYERLOCATER_PREFIX + org.bukkit.ChatColor.DARK_GRAY + " | " + org.bukkit.ChatColor.GRAY + "Position-Getter") && e.getCurrentItem() != null) {
      //     e.setCancelled(true);
      //     Player p = (Player) e.getWhoClicked();

      //     String itemname =  (ChatColor.stripColor(e.getCurrentItem().getItemMeta().getDisplayName()));

      //     if (e.getCurrentItem().getType().equals(Material.GRASS_BLOCK)) {
      //         messigeTransformer.transformprivate(positionSavetter.getPosition(p, itemname), p, itemname);
      //         p.closeInventory();
      //     }

      //     switch (e.getRawSlot()) {
      //         case 0:
      //             break;
      //         case 45: //Back
      //             p.openInventory(mainGUI.Getter());
      //             return;
      //         default:
      //             return;
      //     }

      //     p.closeInventory();
      // }
        MainGUI mainGUI = new MainGUI(main);
        GetPositionConfig getPositions = new GetPositionConfig(main);
        PositionManager positionManager = main.getPositionManager();
        PositionMessageTransformer messigeTransformer = new PositionMessageTransformer();
        GetterPositions getterPositions = new GetterPositions(main);

        if (ChatColor.translateAlternateColorCodes('&', e.getView().getTitle()).contains(main.PLAYERLOCATER_PREFIX + org.bukkit.ChatColor.DARK_GRAY + " | " + org.bukkit.ChatColor.GRAY + "Position-Getter") && e.getCurrentItem() != null) {
            e.setCancelled(true);
            Player p = (Player) e.getWhoClicked();

            int page = 0;
            String addzero = "00";

            //ToDo: Ich muss hier überprüfen wie viele nullen die Seite hat um den Strin (Titler) richtig abzuzihen um die richtige zahl zu bekommen
            //ToDo: Es muss auf der nächsten Seite die Position hinzugefügt werden
            if (getterPositions.getMenu(p).size() >= 9) {
                for (int i = 9; getterPositions.getMenu(p).size() >= i;) {
                    if (getterPositions.getMenu(p).size() > i) {
                        page = Integer.valueOf(e.getView().getTitle().substring(e.getView().getTitle().length() - addzero.length()));
                    } else {
                        addzero = String.valueOf(i);
                        addzero = addzero + "0";
                    }
                }
            } else {
                page = Integer.valueOf(e.getView().getTitle().substring(e.getView().getTitle().length() - 1));
            }

            switch (e.getRawSlot()) {
                case 0:
                    break;
                case 45: //Back
                    if (page == 0){
                        p.openInventory(mainGUI.Getter());
                    } else {
                        p.openInventory(getterPositions.getMenu(p).get(page - 1));
                    }
                    return;
                case 53: //Next
                    if (page != getterPositions.getMenu(p).size() -1){
                        p.openInventory(getterPositions.getMenu(p).get(page + 1));
                    }
                    return;
                default:
                    return;
            }

            p.closeInventory();
        }
    }

    @EventHandler
    public void PlayerGuiGetterClick(InventoryClickEvent e) {
        MainGUI mainGUI = new MainGUI(main);
        GetPositionConfig getPositions = new GetPositionConfig(main);
        PositionManager positionManager = main.getPositionManager();
        PositionMessageTransformer messigeTransformer = new PositionMessageTransformer();
        GetterPlayer getterPlayer = new GetterPlayer(main);

        if (ChatColor.translateAlternateColorCodes('&', e.getView().getTitle()).contains(main.PLAYERLOCATER_PREFIX + org.bukkit.ChatColor.DARK_GRAY + " | " + org.bukkit.ChatColor.GRAY + "Player-Getter") && e.getCurrentItem() != null) {
            e.setCancelled(true);
            Player p = (Player) e.getWhoClicked();

            int page = 0;
            String addzero = "0";

            //ToDo: Ich muss hier überprüfen wie viele nullen die Seite hat um den Strin (Titler) richtig abzuzihen um die richtige zahl zu bekommen
            //ToDo: Es muss richtig gemacht werden das die Seiten nicht weitergehen obwohl nur ein Spieler auf dem Server ist.
            if (getterPlayer.getMenu().size() >= 8) {
                for (int i = 8; getterPlayer.getMenu().size() >= i;) {
                    if (getterPlayer.getMenu().size() > i) {
                        page = Integer.valueOf(e.getView().getTitle().substring(e.getView().getTitle().length() - addzero.length()));
                        break;
                    } else {
                        addzero = String.valueOf(i);
                        addzero = addzero + "0";
                    }
                }
            } else {
                page = Integer.valueOf(e.getView().getTitle().substring(e.getView().getTitle().length() - 1));
            }

            p.sendMessage("addzero" + addzero);
            p.sendMessage("Size" + getterPlayer.getMenu().size());
            p.sendMessage(String.valueOf(page));

            switch (e.getRawSlot()) {
                case 0:
                    break;
                case 45: //Back
                    if (page == 0){
                    p.openInventory(mainGUI.Getter());
                } else {
                        p.openInventory(getterPlayer.getMenu().get(page - 1));
                    }
                    return;
                case 53: //Next
                    if (page != getterPlayer.getMenu().size() -1){
                        p.openInventory(getterPlayer.getMenu().get(page + 1));
                    }
                    return;
                default:
                    return;
            }

            p.closeInventory();
        }
    }

   @EventHandler
   public void SaveGuiClick(InventoryClickEvent e) {
       if (ChatColor.translateAlternateColorCodes('&', e.getView().getTitle()).equals(main.PLAYERLOCATER_PREFIX + org.bukkit.ChatColor.DARK_GRAY + " | " + org.bukkit.ChatColor.GRAY + "Saver") && e.getCurrentItem() != null) {
           Player p = (Player) e.getWhoClicked();
           switch (e.getRawSlot()) {
               case 0: //Cloes
                   break;
               case 2: // Saver
                   String name = ChatColor.stripColor(e.getCurrentItem().getItemMeta().getDisplayName());
                   p.sendMessage("ja");
                   try {
                       positionManager.newPosition(p, name, p.getLocation());
                   } catch (IOException ex) {
                       throw new RuntimeException(ex);
                   } catch (PositionDuplicateException duplicateException) {
                       throw new RuntimeException(duplicateException);
                   }
                   p.sendMessage(main.PLAYERLOCATER_PREFIX + org.bukkit.ChatColor.DARK_GRAY + " ◘ " + org.bukkit.ChatColor.GRAY + "Die Position " + org.bukkit.ChatColor.GREEN.toString() + org.bukkit.ChatColor.BOLD + name + org.bukkit.ChatColor.GRAY + " wurde erfolgreich abgespeichert.");
                   return;
               default:
                   return;
           }

           p.closeInventory();
       }
   }

  // @EventHandler
  // public void onAnvil(PrepareAnvilEvent e) {
  //     MainGUI mainGUI = new MainGUI(main);
  //     if (e.getView().getTitle().equals(main.PLAYERLOCATER_PREFIX + org.bukkit.ChatColor.DARK_GRAY + " | " + org.bukkit.ChatColor.GRAY + "Saver")) {
  //         String name = e.getResult().getItemMeta().getDisplayName();
  //         e.getView().getPlayer().sendMessage(name);
  //     }
  // }
}
