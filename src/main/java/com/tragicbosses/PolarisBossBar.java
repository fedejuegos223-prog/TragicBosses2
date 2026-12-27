package com.tragicbosses;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiComponent;
import net.minecraft.network.chat.contents.TranslatableContents;
import net.minecraft.world.BossEvent;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.client.event.CustomizeGuiOverlayEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

/** Barra nocturna: estrellas, estrella fugaz, luna y polvo violeta. */
@Mod.EventBusSubscriber(modid = TragicBosses.ID, value = Dist.CLIENT)
public class PolarisBossBar {
    @SubscribeEvent
    public static void draw(CustomizeGuiOverlayEvent.BossEventProgress event) {
        var boss = event.getBossEvent();
        if (!(boss.getName().getContents() instanceof TranslatableContents text)
                || !text.getKey().equals("entity.tragicbosses.polaris")) return;
        event.setCanceled(true);
        var pose = event.getPoseStack();
        int x = event.getX(), y = event.getY();
        int filled = (int) (boss.getProgress() * 182);
        boolean fury = boss.getColor() == BossEvent.BossBarColor.RED;
        long time = System.currentTimeMillis() / (fury ? 60 : 120);
        GuiComponent.fill(pose, x - 2, y - 2, x + 184, y + 7, 0xFF8A3CE0);
        GuiComponent.fill(pose, x - 1, y - 1, x + 183, y + 6, 0xFF07061A);
        GuiComponent.fill(pose, x, y, x + filled, y + 5, fury ? 0xFF7A22C8 : 0xFF1C2A78);
        for (int i = 3; i < filled - 2; i += 13) {
            int color = (time / 3 + i) % 4 == 0 ? 0xFFFFFFFF : 0xFF8FA8E8;
            GuiComponent.fill(pose, x + i, y + 1 + i % 3, x + i + 1, y + 2 + i % 3, color);
        }
        int comet = x + (int) (time * 3 % 260);
        if (comet < x + filled) {
            GuiComponent.fill(pose, comet - 10, y + 2, comet, y + 3, 0x80C8A0FF);
            GuiComponent.fill(pose, comet, y + 1, comet + 2, y + 3, 0xFFFFFFFF);
        }
        // luna creciente
        GuiComponent.fill(pose, x - 11, y - 1, x - 5, y + 6, 0xFFE8E0FF);
        GuiComponent.fill(pose, x - 9, y - 1, x - 4, y + 4, 0xFF07061A);
        for (int i = 0; i < 12; i++) {
            int fall = (int) ((time + i * 5L) % 10L);
            int px = x + (i * 31 + 7) % 180;
            GuiComponent.fill(pose, px, y + 7 + fall, px + 1, y + 8 + fall, 0xFFB070FF);
        }
        var font = Minecraft.getInstance().font;
        font.drawShadow(pose, boss.getName(), x + 91 - font.width(boss.getName()) / 2F, y - 12, 0xD8C8FF);
    }
}
