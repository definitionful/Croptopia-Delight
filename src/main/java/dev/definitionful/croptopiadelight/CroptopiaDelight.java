package dev.definitionful.croptopiadelight;

import net.neoforged.fml.common.Mod;

/**
 * Main entry point for Croptopia Delight.
 *
 * <p>Gameplay integration is intentionally data-driven: Farmer's Delight
 * recipes are supplied as datapack resources, so the server and client use
 * the same authoritative recipe definitions.</p>
 */
@Mod(CroptopiaDelight.MOD_ID)
public final class CroptopiaDelight {
    public static final String MOD_ID = "croptopia_delight";

    public CroptopiaDelight() {
        // No client-only classes or eager companion-mod references belong here.
    }
}
