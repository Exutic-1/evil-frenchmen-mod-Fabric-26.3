package net.exutic.evilfrenchmen;

import net.exutic.evilfrenchmen.entity.ModEntities;
import net.exutic.evilfrenchmen.entity.client.*;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.rendering.v1.ModelLayerRegistry;
import net.minecraft.client.renderer.entity.EntityRenderers;

public class EvilFrenchmenClient implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        ModelLayerRegistry.registerModelLayer(ModModelLayerLocations.FRENCHMAN, FrenchmanModel::createBodyLayer);
        EntityRenderers.register(ModEntities.FRENCHMAN, FrenchmanRenderer::new);

        ModelLayerRegistry.registerModelLayer(ModModelLayerLocations.HAUSSMANN, HaussmannModel::createBodyLayer);
        EntityRenderers.register(ModEntities.HAUSSMANN, HaussmannRenderer::new);
    }
}
