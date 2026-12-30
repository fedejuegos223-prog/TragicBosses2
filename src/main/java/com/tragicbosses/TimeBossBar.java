package com.tragicbosses;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiComponent;
import net.minecraft.network.chat.contents.TranslatableContents;
import net.minecraft.world.BossEvent;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.client.event.CustomizeGuiOverlayEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

/** Barra verde con marcas de reloj y una aguja que avanza. */
@Mod.EventBusSubscriber(modid = TragicBosses.ID, value = Dist.CLIENT)
public class TimeBossBar {
    @SubscribeEvent
    public static void draw(CustomizeGuiOverlayEvent.BossEventProgress event) {
        var boss = event.getBossEvent();
        if (!(boss.getName().getContents() instanceof TranslatableContents text)
                || !text.getKey().equals("entity.tragicbosses.time_controller")) return;
        event.setCanceled(true);
        var pose = event.getPoseStack();
        int x = event.getX(), y = event.getY();
        int filled = (int) (boss.getProgress() * 182);
        boolean fury = boss.getColor() == BossEvent.BossBarColor.RED;
        GuiComponent.fill(pose, x - 2, y - 2, x + 184, y + 7, 0xFF9CFF20);
        GuiComponent.fill(pose, x - 1, y - 1, x + 183, y + 6, 0xFF04180C);
        GuiComponent.fill(pose, x, y, x + filled, y + 5, fury ? 0xFF6AE010 : 0xFF2C9A50);
        for (int i = 0; i <= 180; i += 15) GuiComponent.fill(pose, x + i, y, x + i + 1, y + (i % 45 == 0 ? 5 : 2), 0xFFE0FFC0);
        long time = System.currentTimeMillis() / (fury ? 8 : 20);
        int needle = x + (int) (time % 182);
        GuiComponent.fill(pose, needle, y - 4, needle + 1, y + 9, 0xFFFFFFFF);
        var font = Minecraft.getInstance().font;
        font.drawShadow(pose, boss.getName(), x + 91 - font.width(boss.getName()) / 2F, y - 12, 0xD8FFB0);
    }
}
