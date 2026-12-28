package com.example.finder;

import net.minecraft.client.CloudStatus;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.components.EditBox;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ParticleStatus;

public class MenuScreen extends Screen {
    private EditBox name;

    public MenuScreen() {
        super(Component.literal("Simple Finder"));
    }

    private static Component antiLagLabel() {
        return Component.literal("Anti-Lag: " + (FinderMod.antiLag ? "ON" : "OFF"));
    }

    @Override
    protected void init() {
        int x = width / 2 - 100;
        int y = height / 2 - 60;

        name = new EditBox(font, x, y, 200, 20, Component.literal("Player name"));
        name.setMaxLength(16);
        name.setHint(Component.literal("Player name..."));
        name.setValue(FinderMod.target);
        addRenderableWidget(name);

        addRenderableWidget(Button.builder(Component.literal("Highlight player"), b -> {
            FinderMod.target = name.getValue().trim();
            onClose();
        }).bounds(x, y + 25, 200, 20).build());

        addRenderableWidget(Button.builder(Component.literal("Stop highlight"), b -> {
            FinderMod.target = "";
            name.setValue("");
        }).bounds(x, y + 50, 200, 20).build());

        addRenderableWidget(Button.builder(antiLagLabel(), b -> {
            FinderMod.antiLag = !FinderMod.antiLag;
            b.setMessage(antiLagLabel());
        }).bounds(x, y + 110, 200, 20).build());

        addRenderableWidget(Button.builder(Component.literal("FPS Boost"), b -> {
            minecraft.options.cloudStatus().set(CloudStatus.OFF);
            minecraft.options.particles().set(ParticleStatus.MINIMAL);
            minecraft.options.entityShadows().set(false);
            minecraft.options.renderDistance().set(8);
            minecraft.options.save();
            b.setMessage(Component.literal("FPS Boost: applied"));
        }).bounds(x, y + 85, 200, 20).build());
    }
}
