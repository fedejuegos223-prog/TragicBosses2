package com.tragicbosses;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiComponent;
import net.minecraft.network.chat.contents.TranslatableContents;
import net.minecraft.world.BossEvent;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.client.event.CustomizeGuiOverlayEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

/** Barra del jefe final: tres segmentos, uno por forma. */
@Mod.EventBusSubscriber(modid = TragicBosses.ID, value = Dist.CLIENT)
public class OverlordBossBar {
    @SubscribeEvent
    public static void draw(CustomizeGuiOverlayEvent.BossEventProgress event) {
        var boss = event.getBossEvent();
        if (!(boss.getName().getContents() instanceof TranslatableContents text)
                || !text.getKey().equals("entity.tragicbosses.overlord")) return;
        event.setCanceled(true);
        var pose = event.getPoseStack();
        int x = event.getX(), y = event.getY();
        int filled = (int) (boss.getProgress() * 182);
        GuiComponent.fill(pose, x - 2, y - 2, x + 184, y + 8, 0xFF28C8E8);
        GuiComponent.fill(pose, x - 1, y - 1, x + 183, y + 7, 0xFF050508);
        GuiComponent.fill(pose, x, y, x + filled, y + 6, 0xFF8A0C1C);
        GuiComponent.fill(pose, x, y, x + filled, y + 1, 0xFFE04050);
        long time = System.currentTimeMillis() / 90;
        for (int i = 0; i < filled; i += 2) {
            int zig = Math.abs((int) ((i / 2 + time) % 8) - 4);
            GuiComponent.fill(pose, x + i, y + 1 + zig, x + i + 2, y + 2 + zig, 0xFF40E0FF);
        }
        for (int i = 0; i < 9; i++) {
            int px = x + i * 22 + 2;
            GuiComponent.fill(pose, px, y - 5, px + 2, y - 2, 0xFF15151C);
            GuiComponent.fill(pose, px, y + 8, px + 2, y + 11, 0xFF15151C);
        }
        var font = Minecraft.getInstance().font;
        font.drawShadow(pose, boss.getName(), x + 91 - font.width(boss.getName()) / 2F, y - 15, 0x80F0FF);
    }
}
