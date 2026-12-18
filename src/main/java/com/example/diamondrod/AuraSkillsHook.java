package com.example.diamondrod;

import dev.aurelium.auraskills.api.AuraSkillsApi;
import dev.aurelium.auraskills.api.skill.Skills;
import dev.aurelium.auraskills.api.user.SkillsUser;

import java.util.UUID;

/** Only created when the AuraSkills plugin is installed. */
final class AuraSkillsHook {

    void addFishingXp(UUID uuid, double xp) {
        SkillsUser user = AuraSkillsApi.get().getUser(uuid);
        if (user == null) {
            return;
        }
        user.addSkillXp(Skills.FISHING, xp);
    }
}
