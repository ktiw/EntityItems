package Manager;

import org.bukkit.ChatColor;
import org.bukkit.Material;
import org.bukkit.enchantments.Enchantment;
import org.bukkit.entity.EntityType;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;

import java.util.ArrayList;
import java.util.List;

public class MobEntityManager {

    public static ItemStack createSuperSword() {
        ItemStack superSword = new ItemStack(Material.DIAMOND_SWORD);

        ItemMeta meta = superSword.getItemMeta();

        meta.setDisplayName(ChatColor.LIGHT_PURPLE + "Меч Разрушителя");

        List<String> lore = new ArrayList<>();
        lore.add(ChatColor.AQUA + "Могучий артефакт, уничтожающий врагов!");
        meta.setLore(lore);

        meta.addEnchant(Enchantment.DAMAGE_ALL, 10, true);
        meta.addEnchant(Enchantment.DURABILITY, 3, true);

        superSword.setItemMeta(meta);

        return superSword;
    }
    public static void spawnMob(Player player, EntityType type) {
        player.getWorld().spawnEntity(player.getLocation(), type);

    }
}

