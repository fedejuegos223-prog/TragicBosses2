package com.tragicbosses;

import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiComponent;
import net.minecraft.client.gui.components.LerpingBossEvent;
import net.minecraft.network.chat.ComponentContents;
import net.minecraft.network.chat.FormattedText;
import net.minecraft.network.chat.contents.TranslatableContents;
import net.minecraft.world.BossEvent;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.client.event.CustomizeGuiOverlayEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(modid = TragicBosses.ID, value = Dist.CLIENT)
public class FrostBossBar {
    @SubscribeEvent
    public static void draw(CustomizeGuiOverlayEvent.BossEventProgress event) {
        TranslatableContents text;
        LerpingBossEvent boss = event.getBossEvent();
        ComponentContents componentContents = boss.getName().getContents();
        if (!(componentContents instanceof TranslatableContents) || !(text = (TranslatableContents)componentContents).getKey().equals("entity.tragicbosses.empariah")) {
            return;
        }
        event.setCanceled(true);
        PoseStack pose = event.getPoseStack();
        int x = event.getX();
        int y = event.getY();
        int filled = (int)(boss.getProgress() * 182.0f);
        boolean fury = boss.getColor() == BossEvent.BossBarColor.RED;
        GuiComponent.fill((PoseStack)pose, (int)(x - 1), (int)(y - 1), (int)(x + 183), (int)(y + 6), (int)-15983056);
        GuiComponent.fill((PoseStack)pose, (int)x, (int)y, (int)(x + filled), (int)(y + 5), (int)(fury ? -13991984 : -9449227));
        GuiComponent.fill((PoseStack)pose, (int)x, (int)y, (int)(x + filled), (int)(y + 1), (int)-2032897);
        long time = System.currentTimeMillis() / 140L;
        for (int i = 0; i < 10; ++i) {
            int fall = (int)((time + (long)i * 5L) % 12L);
            int px = x + (i * 19 + 6) % 178;
            int py = y - 3 + fall;
            GuiComponent.fill((PoseStack)pose, (int)(px - 1), (int)py, (int)(px + 2), (int)(py + 1), (int)-1);
            GuiComponent.fill((PoseStack)pose, (int)px, (int)(py - 1), (int)(px + 1), (int)(py + 2), (int)-1);
        }
        Font font = Minecraft.getInstance().font;
        font.drawShadow(pose, boss.getName(), (float)(x + 91) - (float)font.width((FormattedText)boss.getName()) / 2.0f, (float)(y - 11), 0xC0F0FF);
    }
}
