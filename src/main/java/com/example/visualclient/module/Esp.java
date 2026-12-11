package com.example.visualclient.module;

import net.minecraft.entity.Entity;
import net.minecraft.entity.player.PlayerEntity;

public class Esp extends Module {
    public Esp() { super("ESP"); }

    @Override
    public void onTick() {
        if (mc.world == null) return;
        for (Entity e : mc.world.getEntities()) {
            if (e instanceof PlayerEntity && e != mc.player) e.setGlowing(true);
        }
    }

    @Override
    protected void onDisable() {
        if (mc.world == null) return;
        for (Entity e : mc.world.getEntities()) {
            if (e instanceof PlayerEntity && e != mc.player) e.setGlowing(false);
        }
    }
}
