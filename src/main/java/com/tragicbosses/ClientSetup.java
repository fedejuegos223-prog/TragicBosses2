package com.tragicbosses;

import net.minecraft.client.renderer.entity.ThrownItemRenderer;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.client.event.EntityRenderersEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(modid = TragicBosses.ID, bus = Mod.EventBusSubscriber.Bus.MOD, value = Dist.CLIENT)
public class ClientSetup {
    @SubscribeEvent
    public static void layers(EntityRenderersEvent.RegisterLayerDefinitions event) {
        event.registerLayerDefinition(AegarModel.LAYER, AegarModel::createLayer);
        event.registerLayerDefinition(ClayModel.LAYER, ClayModel::createLayer);
        event.registerLayerDefinition(EmpariahModel.LAYER, EmpariahModel::createLayer);
        event.registerLayerDefinition(PolarisModel.LAYER, PolarisModel::createLayer);
        event.registerLayerDefinition(KitsunakumaModel.LAYER, KitsuneGeometry::create);
    }

    @SubscribeEvent
    public static void renderers(EntityRenderersEvent.RegisterRenderers event) {
        event.registerEntityRenderer(TragicBosses.AEGAR.get(), AegarRenderer::new);
        event.registerEntityRenderer(TragicBosses.CLAYMATION.get(), ClayRenderer::new);
        event.registerEntityRenderer(TragicBosses.EMPARIAH.get(), EmpariahRenderer::new);
        event.registerEntityRenderer(TragicBosses.ICE_SHARD.get(), IceShardRenderer::new);
        event.registerEntityRenderer(TragicBosses.POLARIS.get(), PolarisRenderer::new);
        event.registerEntityRenderer(TragicBosses.STAR_FX.get(), StarFxRenderer::new);
        event.registerEntityRenderer(TragicBosses.KITSUNAKUMA.get(), KitsunakumaRenderer::new);
        event.registerEntityRenderer(TragicBosses.DARK_ORB.get(), DarkOrbRenderer::new);
        event.registerEntityRenderer(TragicBosses.MUD_BALL.get(), ctx -> new ThrownItemRenderer<>(ctx, 1.6F, false));
        event.registerEntityRenderer(TragicBosses.MORTAR.get(), ctx -> new ThrownItemRenderer<>(ctx, 3.5F, true));
    }
}
