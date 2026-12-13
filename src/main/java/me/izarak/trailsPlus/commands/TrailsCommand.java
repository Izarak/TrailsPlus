package me.izarak.trailsPlus.commands;

import me.izarak.trailsPlus.TrailsPlus;
import me.izarak.trailsPlus.trails.player.PlayerTrails;
import org.bukkit.Bukkit;
import org.bukkit.ChatColor;
import org.bukkit.command.Command;
import org.bukkit.command.CommandSender;
import org.bukkit.command.TabExecutor;
import org.bukkit.entity.Player;
import org.bukkit.permissions.PermissionAttachmentInfo;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

public class TrailsCommand implements TabExecutor {

    final TrailsPlus main;

    public TrailsCommand(TrailsPlus main) {
        this.main = main;
    }

    @Override
    public boolean onCommand(CommandSender commandSender, Command command, String s, String[] strings) {
        PlayerTrails trail;
        switch (strings.length) {
            case 0:
                // TODO Open the trail gui.
                break;
            case 1:
                if (!(commandSender instanceof Player player)) {
                    commandSender.sendMessage(ChatColor.RED + "You must be a player to use this command!");
                    return true;
                }

                if (strings[0].equalsIgnoreCase("clear")) {
                    clearTrails(player);
                    player.sendMessage(ChatColor.GREEN + "Your trails have been cleared!");
                    return true;
                }

                try {
                    trail = PlayerTrails.valueOf(strings[0].toUpperCase()); // Added .toUpperCase() for case-insensitivity
                } catch (IllegalArgumentException exception) {
                    player.sendMessage(ChatColor.RED + "Unknown trail: " + strings[0]);
                    break;
                }

                Collection<PlayerTrails> playerTrails = main.getPlayerTrails(player);
                int maxTrails = getMaxTrails(player);

                if (maxTrails != -1 && playerTrails.size() >= maxTrails && !playerTrails.contains(trail)) {
                    player.sendMessage(ChatColor.RED + "You have too many trails equipped!");
                    boolean color = true;
                    for (PlayerTrails playerTrail : playerTrails) {
                        player.sendMessage((color ? ChatColor.GRAY : ChatColor.DARK_GRAY) + playerTrail.toString());
                        color = !color;
                    }
                    return true;
                }

                String message;
                if (main.setPlayerTrail(player, trail))
                    message = ChatColor.GREEN + "Trail has been activated!";
                else
                    message = ChatColor.RED + "Trail has been deactivated!";

                commandSender.sendMessage(message);
                break;
            case 2:
                Player target = Bukkit.getPlayer(strings[1]);
                if (target == null) {
                    commandSender.sendMessage(ChatColor.RED + "Couldn't find player: " + strings[1]);
                    return true;
                }

                // Handle "/trail clear <player>"
                if (strings[0].equalsIgnoreCase("clear")) {
                    // Optional: Add a permission check so regular players can't clear others' trails
                    if (!commandSender.hasPermission("trailsplus.clear.others")) {
                        commandSender.sendMessage(ChatColor.RED + "You don't have permission to clear other players' trails!");
                        return true;
                    }
                    clearTrails(target);
                    commandSender.sendMessage(ChatColor.GREEN + "Cleared trails for " + target.getName() + "!");
                    return true;
                }

                try {
                    trail = PlayerTrails.valueOf(strings[0].toUpperCase());
                } catch (IllegalArgumentException exception) {
                    commandSender.sendMessage(ChatColor.RED + "Unknown trail: " + strings[0]);
                    break;
                }

                main.setPlayerTrail(target, trail);
                break;
        }
        return true;
    }

    private void clearTrails(Player player) {
        List<PlayerTrails> playerTrails = new ArrayList<>(main.getPlayerTrails(player));
        for (PlayerTrails trail : playerTrails) {
            main.removePlayerTrail(player, trail);
        }
    }


    @Override
    public List<String> onTabComplete(CommandSender commandSender, Command command, String s, String[] strings) {
        List<String> list = new ArrayList<>();

        switch (strings.length) {
            case 1:
                list.add("clear");
                for (PlayerTrails value : PlayerTrails.values()) {
                    if (value.toString().toLowerCase().contains(strings[0]))
                        list.add(value.toString());
                }
                break;
            case 2:
                if (!(commandSender.hasPermission("trailsplus.trail.player.other")))
                    break;
                for (Player onlinePlayer : Bukkit.getOnlinePlayers()) {
                    if (onlinePlayer.getName().toLowerCase().contains(strings[1]))
                        list.add(onlinePlayer.getName());
                }
                break;
        }

        return list;
    }

    /**
     * @param player
     * @return Returns -1 for infinite amount.
     */
    private int getMaxTrails(Player player) {
        int highestValue = 0;
        if (player.isOp())
            return -1;
        for (PermissionAttachmentInfo effectivePermission : player.getEffectivePermissions()) {
            String permissionString = effectivePermission.getPermission().toLowerCase();
            try {
                int value = Integer.parseInt(permissionString.substring("trailsplus.trail.player.".length()));
                if (value < 0)
                    return -1;
                if (value > highestValue)
                    highestValue = value;
            } catch (Exception ignored) {
            }
        }
        return highestValue;
    }

}
