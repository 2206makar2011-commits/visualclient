package com.example.visualclient.module;

import java.util.List;

public class ModuleManager {
    public final Fullbright fullbright = new Fullbright();
    public final Esp esp = new Esp();
    private final List<Module> modules = List.of(fullbright, esp);

    public List<Module> all() { return modules; }

    public void tick() {
        for (Module m : modules) if (m.isEnabled()) m.onTick();
    }
}
