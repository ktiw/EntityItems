package Command;

import Manager.MobEntityManager;
import org.bukkit.ChatColor;

import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;


public class SuperItem implements CommandExecutor {

    @Override
    public boolean onCommand(CommandSender sender, Command command,  String label, String[] args) {

    if (command.getName().equalsIgnoreCase("superitem")) {
        if (!(sender instanceof Player)) {
            sender.sendMessage(ChatColor.RED + "Эту команду могут использовать только игроки.");
            return true;
        }
        Player player = (Player) sender;
        ItemStack superSword = MobEntityManager.createSuperSword();
        player.getInventory().addItem(superSword);
    }
        return false;
    }
}