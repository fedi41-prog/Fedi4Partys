package org.fedi4.fedi4Partys.command;

import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.command.TabCompleter;
import org.bukkit.entity.Player;
import org.fedi4.fedi4Partys.party.Party;
import org.fedi4.fedi4Partys.party.PartyType;

import java.util.HashMap;
import java.util.List;

public class PartyCommand implements CommandExecutor, TabCompleter {




    @Override
    public boolean onCommand(CommandSender sender, Command cmd, String label, String[] args) {

        if (!(sender instanceof Player)) {
            sender.sendMessage("Nur Spieler können diesen Command benutzen.");
            return true;
        }

        Player player = (Player) sender;

        if (args.length < 1) {
            player.sendMessage("§calle Commands: /gift help");
            return true;
        }

        HashMap<Player, Party> playersInPartys = Party.getAllPlayersInPartys();
        HashMap<Player, Party> partyOwners = Party.getAllPartyOwners();

        // ========|CREATE|=========
        if (args[0].equals("create")) {
            PartyType partyType = PartyType.PUBLIC;
            if (args.length == 2 & args[1].equals("private")) {
                partyType = PartyType.PRIVATE;
            }
            if (playersInPartys.containsKey(player)) {
                player.sendMessage("Du bist schon in einer Party!");
                player.sendMessage("Schreibe /party leave um deine party zu verlassen");
            } else {
                Party.create(player, partyType);
                player.sendMessage("Party vom typ: " + partyType + " erstellt");
            }
        }
        // =======|INVITE|=========
        else if (args[0].equals("invite")) { //TODO

        }
        else if (args[0].equals("list")) { //TODO

        }
        else if (args[0].equals("accept")) { //TODO

        }
        else if (args[0].equals("join")) { //TODO

        }


        //Player target;
//
        //if (args[0].equalsIgnoreCase("random")) {
        //    List<Player> online = new ArrayList<>(Bukkit.getOnlinePlayers());
        //    online.remove(player); // sich selbst rausnehmen
        //    if (online.isEmpty()) {
        //        player.sendMessage("§cKeine anderen Spieler online.");
        //        return true;
        //    }
        //    target = online.get((int) (Math.random() * online.size()));
        //} else {
        //    target = Bukkit.getPlayer(args[0]);
        //    if (target == null) {
        //        player.sendMessage("§cSpieler nicht gefunden.");
        //        return true;
        //    }
        //}
//
        //ItemStack item = player.getInventory().getItemInMainHand();
//
        //if (item == null || item.getType().isAir()) {
        //    player.sendMessage("§cDu hast kein Item in der Hand!");
        //    return true;
        //}
//
        //target.getInventory().addItem(item.clone());
        //player.sendMessage("§aDu hast " + target.getName() + " ein Item geschenkt!");
        //target.sendMessage("§eDu hast ein Geschenk von " + player.getName() + " erhalten!");
//
        //return true;
    }

    @Override
    public List<String> onTabComplete(CommandSender sender, Command cmd, String alias, String[] args) {
        //List<String> list = new ArrayList<>();

        //if (args.length == 1) {
        //    list.add("random");
        //    for (Player p : Bukkit.getOnlinePlayers()) {
        //        list.add(p.getName());
        //    }
        //}
        //return list;
    }
}
