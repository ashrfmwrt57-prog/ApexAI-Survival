package com.aiplayer;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.rendereregistry.v1.EntityRendererRegistry;
import net.minecraft.client.render.entity.BipedEntityRenderer;
import net.minecraft.client.render.entity.model.PlayerEntityModel;
import net.minecraft.util.Identifier;

public class AiPlayerClient implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        EntityRendererRegistry.INSTANCE.register(AiPlayerMod.AI_PLAYER, (dispatcher, context) ->
            new BipedEntityRenderer<AiPlayerEntity, PlayerEntityModel<AiPlayerEntity>>(
                    dispatcher, new PlayerEntityModel<>(0.0F, false), 0.5F) {
                @Override
                public Identifier getTexture(AiPlayerEntity entity) {
                    return new Identifier("textures/entity/steve.png");
                }
            });
    }
}
