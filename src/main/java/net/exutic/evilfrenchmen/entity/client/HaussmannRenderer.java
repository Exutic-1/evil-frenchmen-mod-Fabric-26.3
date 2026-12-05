package net.exutic.evilfrenchmen.entity.client;

import net.exutic.evilfrenchmen.EvilFrenchmen;
import net.exutic.evilfrenchmen.entity.custom.HaussmannEntity;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.resources.Identifier;

public class HaussmannRenderer extends MobRenderer<HaussmannEntity, HaussmannRenderState, HaussmannModel> {
    public HaussmannRenderer(EntityRendererProvider.Context context) {
        super(context, new HaussmannModel(context.bakeLayer(ModModelLayerLocations.HAUSSMANN)), 0.45F);
    }

    @Override
    public Identifier getTextureLocation(HaussmannRenderState state) {
        return Identifier.fromNamespaceAndPath(EvilFrenchmen.MOD_ID, "textures/entity/haussmann/haussmann.png");
    }

    @Override
    public HaussmannRenderState createRenderState() {
        return new HaussmannRenderState();
    }

    @Override
    public void extractRenderState(HaussmannEntity entity, HaussmannRenderState state, float partialTicks) {
        super.extractRenderState(entity, state, partialTicks);

        state.idleAnimationState.copyFrom(entity.idleAnimationState);
    }
}
