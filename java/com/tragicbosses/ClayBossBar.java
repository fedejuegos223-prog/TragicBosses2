package com.tragicbosses;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiComponent;
import net.minecraft.network.chat.contents.TranslatableContents;
import net.minecraft.world.BossEvent;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.client.event.CustomizeGuiOverlayEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

/** Barra naranja con arcilla picada. En furia se oscurece y se agrieta. */
@Mod.EventBusSubscriber(modid = TragicBosses.ID, value = Dist.CLIENT)
public class ClayBossBar {
    @SubscribeEvent
    public static void draw(CustomizeGuiOverlayEvent.BossEventProgress event) {
        var boss = event.getBossEvent();
        if (!(boss.getName().getContents() instanceof TranslatableContents text)
                || !text.getKey().equals("entity.tragicbosses.claymation")) return;
        event.setCanceled(true);
        var pose = event.getPoseStack();
        int x = event.getX(), y = event.getY();
        int filled = (int) (boss.getProgress() * 182);
        boolean fury = boss.getColor() == BossEvent.BossBarColor.RED;
        GuiComponent.fill(pose, x - 1, y - 1, x + 183, y + 6, 0xFF2A1206);
        GuiComponent.fill(pose, x, y, x + filled, y + 5, fury ? 0xFFB4500C : 0xFFF07C1C);
        GuiComponent.fill(pose, x, y, x + filled, y + 1, fury ? 0xFFD8701C : 0xFFFFA850);
        if (fury) {
            for (int i = 9; i < filled; i += 17) {
                GuiComponent.fill(pose, x + i, y, x + i + 1, y + 2, 0xFF2A1206);
                GuiComponent.fill(pose, x + i + 1, y + 2, x + i + 2, y + 5, 0xFF2A1206);
            }
        }
        long time = System.currentTimeMillis() / 110;
        for (int i = 0; i < 14; i++) {
            int fall = (int) ((time + i * 7L) % 10L);
            int px = x + (i * 13 + 4) % 180;
            int py = y + 5 + fall;
            int size = i % 3 == 0 ? 2 : 1;
            if (px < x + filled && fall < 8) {
                GuiComponent.fill(pose, px, py, px + size, py + size, i % 2 == 0 ? 0xFFC8682C : 0xFF8E4420);
            }
        }
        var font = Minecraft.getInstance().font;
        font.drawShadow(pose, boss.getName(), x + 91 - font.width(boss.getName()) / 2F, y - 10, 0xFFA040);
    }
}
