package com.tragicbosses;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiComponent;
import net.minecraft.network.chat.contents.TranslatableContents;
import net.minecraft.world.BossEvent;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.client.event.CustomizeGuiOverlayEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

/** Barra celeste con copos de nieve. */
@Mod.EventBusSubscriber(modid = TragicBosses.ID, value = Dist.CLIENT)
public class FrostBossBar {
    @SubscribeEvent
    public static void draw(CustomizeGuiOverlayEvent.BossEventProgress event) {
        var boss = event.getBossEvent();
        if (!(boss.getName().getContents() instanceof TranslatableContents text)
                || !text.getKey().equals("entity.tragicbosses.empariah")) return;
        event.setCanceled(true);
        var pose = event.getPoseStack();
        int x = event.getX(), y = event.getY();
        int filled = (int) (boss.getProgress() * 182);
        boolean fury = boss.getColor() == BossEvent.BossBarColor.RED;
        GuiComponent.fill(pose, x - 1, y - 1, x + 183, y + 6, 0xFF0C1E30);
        GuiComponent.fill(pose, x, y, x + filled, y + 5, fury ? 0xFF2A7FD0 : 0xFF6FD0F5);
        GuiComponent.fill(pose, x, y, x + filled, y + 1, 0xFFE0FAFF);
        long time = System.currentTimeMillis() / 140;
        for (int i = 0; i < 10; i++) {
            int fall = (int) ((time + i * 5L) % 12L);
            int px = x + (i * 19 + 6) % 178, py = y - 3 + fall;
            GuiComponent.fill(pose, px - 1, py, px + 2, py + 1, 0xFFFFFFFF);
            GuiComponent.fill(pose, px, py - 1, px + 1, py + 2, 0xFFFFFFFF);
        }
        var font = Minecraft.getInstance().font;
        font.drawShadow(pose, boss.getName(), x + 91 - font.width(boss.getName()) / 2F, y - 11, 0xC0F0FF);
    }
}
