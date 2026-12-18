package com.example.diamondrod;

import org.bukkit.command.PluginCommand;
import org.bukkit.entity.Player;
import org.bukkit.plugin.java.JavaPlugin;

public final class DiamondRodPlugin extends JavaPlugin {

    private RodItem rod;
    private AuraSkillsHook auraSkills;

    @Override
    public void onEnable() {
        saveDefaultConfig();
        this.rod = new RodItem(this);

        getServer().getPluginManager().registerEvents(new FishListener(this), this);

        PluginCommand cmd = getCommand("diamondrod");
        if (cmd != null) {
            GiveCommand handler = new GiveCommand(this);
            cmd.setExecutor(handler);
            cmd.setTabCompleter(handler);
        }

        if (getServer().getPluginManager().getPlugin("AuraSkills") != null) {
            try {
                this.auraSkills = new AuraSkillsHook();
                getLogger().info("Hooked into AuraSkills.");
            } catch (Throwable t) {
                getLogger().warning("AuraSkills found but the hook failed: " + t);
            }
        }
    }

    public RodItem rod() {
        return rod;
    }

    /** Gives fishing XP through AuraSkills for one Diamond Rod catch. */
    public void awardFishingXp(Player player) {
        if (auraSkills == null) {
            return;
        }
        double xp = getConfig().getDouble("auraskills-xp", 10.0);
        if (xp <= 0) {
            return;
        }
        try {
            auraSkills.addFishingXp(player.getUniqueId(), xp);
        } catch (Throwable t) {
            getLogger().warning("Could not give AuraSkills XP: " + t);
        }
    }
}
