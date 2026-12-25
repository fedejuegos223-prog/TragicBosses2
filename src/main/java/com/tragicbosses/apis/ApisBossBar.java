package com.tragicbosses.apis;

import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiComponent;
import net.minecraft.network.chat.contents.TranslatableContents;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.client.event.CustomizeGuiOverlayEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

/** Barra de vida dorada con brillitos. */
@Mod.EventBusSubscriber(modid = ApisRegistry.MODID, value = Dist.CLIENT)
public final class ApisBossBar {
    @SubscribeEvent
    public static void draw(CustomizeGuiOverlayEvent.BossEventProgress event) {
        var boss = event.getBossEvent();
        if (!(boss.getName().getContents() instanceof TranslatableContents text)
                || !text.getKey().equals("entity.tragicbosses.apis")) {
            return;
        }
        event.setCanceled(true);
        PoseStack pose = event.getPoseStack();
        int x = event.getX();
        int y = event.getY();
        int filled = (int) (boss.getProgress() * 182F);

        GuiComponent.fill(pose, x - 1, y - 1, x + 183, y + 6, 0xFF3A2400);
        GuiComponent.fill(pose, x, y, x + 182, y + 5, 0xFF5C3D08);
        GuiComponent.fill(pose, x, y, x + filled, y + 5, 0xFFE0A000);
        GuiComponent.fill(pose, x, y, x + filled, y + 2, 0xFFFFD83D);

        long time = System.currentTimeMillis() / 100L;
        int shine = (int) (time * 4L % 220L);
        if (shine < filled) {
            GuiComponent.fill(pose, x + shine, y, x + Math.min(filled, shine + 6), y + 5, 0x80FFFFFF);
        }
        // Brillitos en forma de estrella que aparecen y desaparecen
        for (int i = 0; i < 9; i++) {
            int phase = (int) ((time + i * 5L) % 12L);
            int size = phase < 6 ? phase / 2 : (11 - phase) / 2;
            int sx = x + 6 + i * 21 + (int) ((time + i * 5L) / 12L * 13L % 9L);
            int sy = y + (i % 2 == 0 ? -1 : 6);
            GuiComponent.fill(pose, sx - size, sy, sx + size + 1, sy + 1, 0xFFFFF3A0);
            GuiComponent.fill(pose, sx, sy - size, sx + 1, sy + size + 1, 0xFFFFF3A0);
        }

        var font = Minecraft.getInstance().font;
        font.drawShadow(pose, boss.getName(), x + 91 - font.width(boss.getName()) / 2F, y - 10, 0xFFD83D);
    }
}
