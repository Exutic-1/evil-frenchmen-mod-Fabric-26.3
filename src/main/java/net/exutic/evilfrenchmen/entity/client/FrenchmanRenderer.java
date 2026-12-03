package net.exutic.evilfrenchmen.entity.client;

import net.exutic.evilfrenchmen.EvilFrenchmen;
import net.exutic.evilfrenchmen.entity.custom.FrenchmanEntity;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.resources.Identifier;

public class FrenchmanRenderer extends MobRenderer<FrenchmanEntity, FrenchmanRenderState, FrenchmanModel> {
    public FrenchmanRenderer(EntityRendererProvider.Context context) {
        super(context, new FrenchmanModel(context.bakeLayer(ModModelLayerLocations.FRENCHMAN)), 0.45F);
    }

    @Override
    public Identifier getTextureLocation(FrenchmanRenderState state) {
        return Identifier.fromNamespaceAndPath(EvilFrenchmen.MOD_ID, "textures/entity/frenchman/frenchman.png");
    }

    @Override
    public FrenchmanRenderState createRenderState() {
        return new FrenchmanRenderState();
    }

    @Override
    public void extractRenderState(FrenchmanEntity entity, FrenchmanRenderState state, float partialTicks) {
        super.extractRenderState(entity, state, partialTicks);

        state.idleAnimationState.copyFrom(entity.idleAnimationState);
    }
}
