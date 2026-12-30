package com.tragicbosses;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiComponent;
import net.minecraft.network.chat.contents.TranslatableContents;
import net.minecraft.world.BossEvent;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.client.event.CustomizeGuiOverlayEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

/** Barra negra y violeta con un ojo que parpadea. */
@Mod.EventBusSubscriber(modid = TragicBosses.ID, value = Dist.CLIENT)
public class EnyvilBossBar {
    @SubscribeEvent
    public static void draw(CustomizeGuiOverlayEvent.BossEventProgress event) {
        var boss = event.getBossEvent();
        if (!(boss.getName().getContents() instanceof TranslatableContents text)
                || !text.getKey().equals("entity.tragicbosses.enyvil")) return;
        event.setCanceled(true);
        var pose = event.getPoseStack();
        int x = event.getX(), y = event.getY();
        int filled = (int) (boss.getProgress() * 182);
        boolean fury = boss.getColor() == BossEvent.BossBarColor.RED;
        GuiComponent.fill(pose, x - 1, y - 1, x + 183, y + 6, 0xFF0A020E);
        GuiComponent.fill(pose, x, y, x + filled, y + 5, fury ? 0xFFC0106E : 0xFF5A1878);
        GuiComponent.fill(pose, x, y, x + filled, y + 1, 0xFFFF50C0);
        long time = System.currentTimeMillis() / 120;
        for (int i = 0; i < 10; i++) {
            int px = x + (int) ((i * 19 + time) % 180);
            if (px < x + filled) GuiComponent.fill(pose, px, y + 2 + i % 3, px + 2, y + 3 + i % 3, 0xFF100418);
        }
        boolean blink = time % 30 < 2;
        GuiComponent.fill(pose, x + 85, y - 1, x + 97, y + 6, 0xFF0A020E);
        GuiComponent.fill(pose, x + 87, y + (blink ? 2 : 0), x + 95, y + (blink ? 3 : 5), 0xFFFF20A8);
        if (!blink) GuiComponent.fill(pose, x + 90, y + 1, x + 92, y + 4, 0xFFFFD0F0);
        var font = Minecraft.getInstance().font;
        font.drawShadow(pose, boss.getName(), x + 91 - font.width(boss.getName()) / 2F, y - 11, 0xF070D0);
    }
}
