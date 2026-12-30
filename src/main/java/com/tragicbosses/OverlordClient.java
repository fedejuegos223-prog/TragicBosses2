package com.tragicbosses;

import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.client.event.EntityRenderersEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(modid = TragicBosses.ID, bus = Mod.EventBusSubscriber.Bus.MOD, value = Dist.CLIENT)
public class OverlordClient {
    @SubscribeEvent
    public static void layers(EntityRenderersEvent.RegisterLayerDefinitions event) {
        event.registerLayerDefinition(OverlordModel.COCOON, OverlordModel::cocoon);
        event.registerLayerDefinition(OverlordModel.COMBAT, OverlordModel::combat);
        event.registerLayerDefinition(OverlordModel.CORE, OverlordModel::core);
    }

    @SubscribeEvent
    public static void renderers(EntityRenderersEvent.RegisterRenderers event) {
        event.registerEntityRenderer(OverlordRegistry.BOSS, OverlordRenderer::new);
        event.registerEntityRenderer(OverlordRegistry.FX, OverlordFxRenderer::new);
    }
}
