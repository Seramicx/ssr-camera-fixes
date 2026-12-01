package com.ssrcamerafixes.compat;

import net.minecraft.client.KeyMapping;

public final class CombatRollHelper {

    private static volatile boolean resolved;
    private static volatile boolean loaded;
    private static KeyMapping rollKey;

    private CombatRollHelper() {}

    private static synchronized void resolve() {
        if (resolved) return;
        resolved = true;
        if (!CompatSwitches.enabled("combatroll")) return;
        try {
            Class.forName("net.combat_roll.CombatRollMod");
            loaded = true;
        } catch (ClassNotFoundException ignored) {}
    }

    public static boolean isLoaded() {
        if (!resolved) resolve();
        return loaded;
    }

    public static boolean isRollKeyDown() {
        if (!isLoaded()) return false;
        if (rollKey == null) {
            try {
                rollKey = (KeyMapping) Class.forName("net.combat_roll.client.Keybindings").getField("roll").get(null);
            } catch (Throwable t) {
                loaded = false;
                return false;
            }
        }
        return rollKey.isDown();
    }
}
