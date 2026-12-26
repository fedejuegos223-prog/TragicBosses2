package com.tragicbosses;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiComponent;
import net.minecraft.network.chat.contents.TranslatableContents;
import net.minecraft.world.BossEvent;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.client.event.CustomizeGuiOverlayEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(modid = TragicBosses.ID, value = Dist.CLIENT)
public class BossBarOverlay {
    @SubscribeEvent
    public static void draw(CustomizeGuiOverlayEvent.BossEventProgress event) {
        var boss = event.getBossEvent();
        if (boss.getColor() != BossEvent.BossBarColor.RED
                || !(boss.getName().getContents() instanceof TranslatableContents text)
                || !(text.getKey().equals("entity.tragicbosses.aegar") || text.getKey().equals("entity.tragicbosses.claymation"))) return;
        event.setCanceled(true);
        var pose = event.getPoseStack();
        var mc = Minecraft.getInstance();
        int x = event.getX(), y = event.getY();
        int filled = (int) (boss.getProgress() * 182);
        GuiComponent.fill(pose, x - 1, y - 1, x + 183, y + 6, 0xFF1A0000);
        GuiComponent.fill(pose, x, y, x + filled, y + 5, 0xFFC8141E);
        GuiComponent.fill(pose, x, y, x + filled, y + 1, 0xFFFF6A5A);
        long time = System.currentTimeMillis() / 120;
        for (int i = 0; i < filled; i++) {
            int zig = Math.abs((int) ((i + time) % 8) - 4);
            if ((i + time * 3) % 40 < 18) GuiComponent.fill(pose, x + i, y + zig, x + i + 1, y + zig + 2, 0xFFFFE850);
        }
        for (int i = 0; i < 5; i++) {
            int bx = x + (int) ((i * 41 + time * 7) % 178);
            GuiComponent.fill(pose, bx + 2, y - 4, bx + 3, y - 2, 0xFFFFF29A);
            GuiComponent.fill(pose, bx + 1, y - 2, bx + 2, y, 0xFFFFF29A);
            GuiComponent.fill(pose, bx, y + 6, bx + 1, y + 9, 0xFFFFD030);
        }
        int width = mc.font.width(boss.getName());
        mc.font.drawShadow(pose, boss.getName(), x + 91 - width / 2F, y - 10, 0xFFFFFF);
    }
}
