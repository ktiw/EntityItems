package Command;

import Manager.MobEntityManager;
import org.bukkit.ChatColor;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.EntityType;
import org.bukkit.entity.Player;

public class SpawnMob implements CommandExecutor {

    @Override
    public boolean onCommand(CommandSender sender, Command command, String label, String[] args) {

        if (command.getName().equalsIgnoreCase("spawnmob")) {
            if (!(sender instanceof Player)) {
                sender.sendMessage(ChatColor.RED + "Эту команду могут использовать только игроки.");
                return true;
            }
            Player player = (Player) sender;
            if (args.length == 0) {
                player.sendMessage(ChatColor.YELLOW + "Использование: /spawnmob <тип_сущности>");
                return true;
            }

            EntityType entityType;
            try {
                entityType = EntityType.valueOf(args[0].toUpperCase()); // Получаем тип сущности по имени
            } catch (IllegalArgumentException e) {
                player.sendMessage(ChatColor.RED + "Сущность с названием '" + args[0] + "' не найдена!");
                return true;
            }

            MobEntityManager.spawnMob(player, entityType);
            player.sendMessage(ChatColor.GREEN + "Сущность " + ChatColor.YELLOW + entityType.name() + ChatColor.GREEN + " заспавнена.");
            return true;
        }
        return false;
    }

}
