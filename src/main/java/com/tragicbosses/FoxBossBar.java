package com.tragicbosses;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiComponent;
import net.minecraft.network.chat.contents.TranslatableContents;
import net.minecraft.world.BossEvent;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.client.event.CustomizeGuiOverlayEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

/** Barra naranja rojiza con llamas azules. */
@Mod.EventBusSubscriber(modid = TragicBosses.ID, value = Dist.CLIENT)
public class FoxBossBar {
    @SubscribeEvent
    public static void draw(CustomizeGuiOverlayEvent.BossEventProgress event) {
        var boss = event.getBossEvent();
        if (!(boss.getName().getContents() instanceof TranslatableContents text)
                || !text.getKey().equals("entity.tragicbosses.kitsunakuma")) return;
        event.setCanceled(true);
        var pose = event.getPoseStack();
        int x = event.getX(), y = event.getY();
        int filled = (int) (boss.getProgress() * 182);
        boolean fury = boss.getColor() == BossEvent.BossBarColor.RED;
        GuiComponent.fill(pose, x - 1, y - 1, x + 183, y + 6, 0xFF2A0A06);
        GuiComponent.fill(pose, x, y, x + filled, y + 5, fury ? 0xFFC42018 : 0xFFE8501C);
        GuiComponent.fill(pose, x, y, x + filled, y + 1, 0xFFFF9048);
        long time = System.currentTimeMillis() / 90;
        for (int i = 0; i < 12; i++) {
            int px = x + i * 16 + 3;
            if (px > x + filled) break;
            int h = 2 + (int) ((time + i * 3L) % (fury ? 6L : 4L));
            GuiComponent.fill(pose, px, y - h + 1, px + 3, y + 1, 0xC01E96FF);
            GuiComponent.fill(pose, px + 1, y - h - 1, px + 2, y - h + 2, 0xFF78E6FF);
        }
        var font = Minecraft.getInstance().font;
        font.drawShadow(pose, boss.getName(), x + 91 - font.width(boss.getName()) / 2F, y - 11, 0xFFB070);
    }
}
