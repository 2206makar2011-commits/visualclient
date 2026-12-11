package com.example.visualclient;

import com.example.visualclient.module.Module;
import com.example.visualclient.module.ModuleManager;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.fabricmc.fabric.api.client.rendering.v1.HudRenderCallback;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.client.util.InputUtil;
import org.lwjgl.glfw.GLFW;

import java.awt.Color;
import java.util.Comparator;
import java.util.List;

public class VisualClient implements ClientModInitializer {
    public static final ModuleManager MODULES = new ModuleManager();

    private static final String CAT = "category.visualclient";
    private KeyBinding fullbrightKey, espKey;

    @Override
    public void onInitializeClient() {
        fullbrightKey = KeyBindingHelper.registerKeyBinding(
            new KeyBinding("key.visualclient.fullbright", InputUtil.Type.KEYSYM, GLFW.GLFW_KEY_B, CAT));
        espKey = KeyBindingHelper.registerKeyBinding(
            new KeyBinding("key.visualclient.esp", InputUtil.Type.KEYSYM, GLFW.GLFW_KEY_V, CAT));

        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            while (fullbrightKey.wasPressed()) MODULES.fullbright.toggle();
            while (espKey.wasPressed()) MODULES.esp.toggle();
            MODULES.tick();
        });

        HudRenderCallback.EVENT.register((ctx, tickCounter) -> {
            MinecraftClient mc = MinecraftClient.getInstance();
            if (mc.options.hudHidden) return;
            var tr = mc.textRenderer;
            long t = System.currentTimeMillis();

            ctx.drawTextWithShadow(tr, "Visual Client", 4, 4, rainbow(t, 0));

            List<Module> active = MODULES.all().stream()
                .filter(Module::isEnabled)
                .sorted(Comparator.comparingInt((Module m) -> tr.getWidth(m.getName())).reversed())
                .toList();
            int w = ctx.getScaledWindowWidth();
            int y = 4;
            for (int i = 0; i < active.size(); i++) {
                String n = active.get(i).getName();
                ctx.drawTextWithShadow(tr, n, w - tr.getWidth(n) - 4, y, rainbow(t, i * 200));
                y += tr.fontHeight + 2;
            }
        });
    }

    private static int rainbow(long time, int offset) {
        float hue = ((time + offset) % 4000) / 4000f;
        return 0xFF000000 | Color.HSBtoRGB(hue, 0.7f, 1f);
    }
}
