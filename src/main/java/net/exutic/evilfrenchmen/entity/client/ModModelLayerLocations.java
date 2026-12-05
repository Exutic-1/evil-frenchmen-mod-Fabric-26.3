package net.exutic.evilfrenchmen.entity.client;

import net.exutic.evilfrenchmen.EvilFrenchmen;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.resources.Identifier;

public class ModModelLayerLocations {
    public static final ModelLayerLocation FRENCHMAN =
            new ModelLayerLocation(Identifier.fromNamespaceAndPath(EvilFrenchmen.MOD_ID, "frenchman"), "main");
    public static final ModelLayerLocation HAUSSMANN =
            new ModelLayerLocation(Identifier.fromNamespaceAndPath(EvilFrenchmen.MOD_ID, "haussmann"), "main");
}
