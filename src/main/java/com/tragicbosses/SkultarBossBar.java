package com.tragicbosses;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiComponent;
import net.minecraft.network.chat.contents.TranslatableContents;
import net.minecraft.world.BossEvent;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.client.event.CustomizeGuiOverlayEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

/** Barra de hueso y sangre, con calaveras. */
@Mod.EventBusSubscriber(modid = TragicBosses.ID, value = Dist.CLIENT)
public class SkultarBossBar {
    @SubscribeEvent
    public static void draw(CustomizeGuiOverlayEvent.BossEventProgress event) {
        var boss = event.getBossEvent();
        if (!(boss.getName().getContents() instanceof TranslatableContents text)
                || !text.getKey().equals("entity.tragicbosses.skultar")) return;
        event.setCanceled(true);
        var pose = event.getPoseStack();
        int x = event.getX(), y = event.getY();
        int filled = (int) (boss.getProgress() * 182);
        boolean fury = boss.getColor() == BossEvent.BossBarColor.RED;
        GuiComponent.fill(pose, x - 2, y - 2, x + 184, y + 7, 0xFFCEC6B0);
        GuiComponent.fill(pose, x - 1, y - 1, x + 183, y + 6, 0xFF160606);
        GuiComponent.fill(pose, x, y, x + filled, y + 5, fury ? 0xFFE0141C : 0xFF8A0C12);
        for (int i = 8; i < 182; i += 14) GuiComponent.fill(pose, x + i, y - 1, x + i + 2, y + 6, 0x90CEC6B0);
        long time = System.currentTimeMillis() / (fury ? 60 : 130);
        for (int i = 0; i < 8; i++) {
            int fall = (int) ((time + i * 4L) % 9L);
            GuiComponent.fill(pose, x + (i * 41 + 11) % 180, y + 7 + fall, x + (i * 41 + 11) % 180 + 1, y + 9 + fall, 0xFFB01018);
        }
        for (int sx : new int[]{x - 13, x + 185}) {
            GuiComponent.fill(pose, sx, y - 3, sx + 10, y + 5, 0xFFDCD6C2);
            GuiComponent.fill(pose, sx + 2, y + 5, sx + 8, y + 8, 0xFFDCD6C2);
            GuiComponent.fill(pose, sx + 2, y, sx + 4, y + 2, 0xFFC01018);
            GuiComponent.fill(pose, sx + 6, y, sx + 8, y + 2, 0xFFC01018);
        }
        var font = Minecraft.getInstance().font;
        font.drawShadow(pose, boss.getName(), x + 91 - font.width(boss.getName()) / 2F, y - 12, 0xF0E8D0);
    }
}
