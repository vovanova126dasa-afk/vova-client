package ru.vova.client;

import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;
import net.minecraft.client.input.MouseButtonEvent;
public final class VovaClickScreen extends Screen {
    private static final int PURPLE = 0xFFB56CFF;
    private static final int PANEL = 0xF0181422;
    private static final int ROW = 0xFF292235;
    private static final int HOVER = 0xFF45315C;
    private static final int TEXT = 0xFFF7F1FF;
    private static final int MUTED = 0xFFB8AFC5;
    private static final int GREEN = 0xFF79E6B2;
    private static final int RED = 0xFFFF8297;
    private int left, top;
    private int tab; // 0 visuals, 1 pvp, 2 aura lab

    public VovaClickScreen() { super(Component.literal("VOVA CLIENT")); }

    @Override protected void init() { left = (width - 430) / 2; top = (height - 300) / 2; }

    @Override public void render(GuiGraphics g, int mouseX, int mouseY, float delta) {
        renderBackground(g, mouseX, mouseY, delta);
        int right = left + 430, bottom = top + 300;
        g.fill(left, top, right, bottom, PANEL);
        g.fill(left, top, right, top + 3, PURPLE);
        g.drawString(font, "VOVA CLIENT", left + 18, top + 13, PURPLE, false);
        g.drawString(font, "1.21.11  |  FABRIC  |  BETA 0.3", right - 170, top + 15, MUTED, false);
        String[] tabs = {"VISUALS", "PVP HUD", "KILLAURA LAB"};
        for (int i = 0; i < tabs.length; i++) {
            int x = left + 16 + i * 132;
            int c = tab == i ? HOVER : ROW;
            g.fill(x, top + 42, x + 124, top + 66, c);
            if (tab == i) g.fill(x, top + 63, x + 124, top + 66, PURPLE);
            centered(g, tabs[i], x + 62, top + 50, tab == i ? PURPLE : MUTED);
        }
        if (tab == 0) renderVisuals(g, mouseX, mouseY);
        else if (tab == 1) renderPvp(g, mouseX, mouseY);
        else renderAuraLab(g, mouseX, mouseY);
        g.drawString(font, "RIGHT SHIFT: menu   |   ESC: close", left + 17, bottom - 19, MUTED, false);
        super.render(g, mouseX, mouseY, delta);
    }

    private void renderVisuals(GuiGraphics g, int mx, int my) {
        String[] names = {"FPS Counter", "Vitals HUD", "Coordinates", "Keystrokes", "Armor Status"};
        boolean[] values = {VovaFeatures.showFps, VovaFeatures.showVitals, VovaFeatures.showCoordinates, VovaFeatures.showKeystrokes, VovaFeatures.showArmor};
        for (int i = 0; i < names.length; i++) toggleRow(g, mx, my, i, names[i], values[i]);
    }

    private void renderPvp(GuiGraphics g, int mx, int my) {
        String[] names = {"CPS Counter", "Combo Counter", "Target HUD (manual)", "Armor Status"};
        boolean[] values = {VovaFeatures.showCps, VovaFeatures.showCombo, true, VovaFeatures.showArmor};
        for (int i = 0; i < names.length; i++) toggleRow(g, mx, my, i, names[i], values[i]);
        g.drawString(font, "CPS / combo are display-only counters in this build.", left + 20, top + 218, MUTED, false);
    }

    private void renderAuraLab(GuiGraphics g, int mx, int my) {
        g.drawString(font, "KILLAURA TEST PROFILE", left + 20, top + 82, PURPLE, false);
        g.drawString(font, "Simulation settings only — no automatic attacks or packets.", left + 20, top + 98, MUTED, false);
        settingRow(g, mx, my, 0, "Test range", String.format(java.util.Locale.ROOT, "%.1f blocks", VovaFeatures.testRange));
        settingRow(g, mx, my, 1, "Test CPS", Integer.toString(VovaFeatures.testCps));
        settingRow(g, mx, my, 2, "Target mode", new String[]{"Players", "Mobs", "All"}[VovaFeatures.targetMode]);
        settingRow(g, mx, my, 3, "Priority", new String[]{"Nearest", "Lowest health"}[VovaFeatures.targetPriority]);
        settingRow(g, mx, my, 4, "Server profile", new String[]{"Local test", "Grim test", "Custom"}[VovaFeatures.serverProfile]);
        toggleRow(g, mx, my, 5, "Players filter", VovaFeatures.players);
        toggleRow(g, mx, my, 6, "Mobs filter", VovaFeatures.mobs);
        toggleRow(g, mx, my, 7, "Team check", VovaFeatures.teamCheck);
        toggleRow(g, mx, my, 8, "Debug log", VovaFeatures.debug);
        g.drawString(font, "Click a setting to cycle; +/- changes range and CPS.", left + 20, top + 270, MUTED, false);
    }

    private void toggleRow(GuiGraphics g, int mx, int my, int row, String name, boolean enabled) {
        int y = top + 80 + row * 34;
        boolean hover = mx >= left + 17 && mx <= left + 413 && my >= y && my <= y + 27;
        g.fill(left + 17, y, left + 413, y + 27, hover ? HOVER : ROW);
        g.drawString(font, name, left + 27, y + 9, TEXT, false);
        g.drawString(font, enabled ? "ON" : "OFF", left + 375, y + 9, enabled ? GREEN : RED, false);
    }

    private void settingRow(GuiGraphics g, int mx, int my, int row, String name, String value) {
        int y = top + 116 + row * 28;
        boolean hover = mx >= left + 17 && mx <= left + 413 && my >= y && my <= y + 23;
        g.fill(left + 17, y, left + 413, y + 23, hover ? HOVER : ROW);
        g.drawString(font, name, left + 27, y + 7, TEXT, false);
        g.drawString(font, value + "  ‹  ›", left + 310, y + 7, PURPLE, false);
    }

    private void centered(GuiGraphics g, String text, int cx, int y, int color) {
        g.drawString(font, text, cx - font.width(text) / 2, y, color, false);
    }

    @Override
public boolean mouseClicked(MouseButtonEvent click, boolean doubled) {
    double mx = click.x();
    double my = click.y();
    int button = click.button();

    if (button != 0) return super.mouseClicked(click, doubled);

    for (int i = 0; i < 3; i++) {
        int x = left + 16 + i * 132;
        if (inside(mx, my, x, top + 42, x + 124, top + 66)) {
            tab = i;
            return true;
        }
    }

    if (tab == 0 && clickToggle(mx, my, 5)) return true;
    if (tab == 1 && clickToggle(mx, my, 4)) return true;

    if (tab == 2) {
        int setting = (int)((my - (top + 116)) / 28);

        if (mx >= left + 17 && mx <= left + 413 && setting >= 0 && setting <= 4) {
            switch (setting) {
                case 0 -> VovaFeatures.testRange = clamp(VovaFeatures.testRange + (mx < left + 215 ? -0.5 : 0.5), 1.0, 6.0);
                case 1 -> VovaFeatures.testCps = (int)clamp(VovaFeatures.testCps + (mx < left + 215 ? -1 : 1), 1, 20);
                case 2 -> VovaFeatures.targetMode = (VovaFeatures.targetMode + 1) % 3;
                case 3 -> VovaFeatures.targetPriority = (VovaFeatures.targetPriority + 1) % 2;
                case 4 -> VovaFeatures.serverProfile = (VovaFeatures.serverProfile + 1) % 3;
            }
            return true;
        }

        for (int i = 0; i < 4; i++) {
            if (rowHit(mx, my, 5 + i)) {
                switch (i) {
                    case 0 -> VovaFeatures.players = !VovaFeatures.players;
                    case 1 -> VovaFeatures.mobs = !VovaFeatures.mobs;
                    case 2 -> VovaFeatures.teamCheck = !VovaFeatures.teamCheck;
                    case 3 -> VovaFeatures.debug = !VovaFeatures.debug;
                }
                return true;
            }
        }
    }

    return super.mouseClicked(click, doubled);
}
    private boolean clickToggle(double mx, double my, int count) {
        for (int i = 0; i < count; i++) if (rowHit(mx, my, i)) {
            if (tab == 0) switch (i) { case 0 -> VovaFeatures.showFps = !VovaFeatures.showFps; case 1 -> VovaFeatures.showVitals = !VovaFeatures.showVitals; case 2 -> VovaFeatures.showCoordinates = !VovaFeatures.showCoordinates; case 3 -> VovaFeatures.showKeystrokes = !VovaFeatures.showKeystrokes; case 4 -> VovaFeatures.showArmor = !VovaFeatures.showArmor; }
            else switch (i) { case 0 -> VovaFeatures.showCps = !VovaFeatures.showCps; case 1 -> VovaFeatures.showCombo = !VovaFeatures.showCombo; case 3 -> VovaFeatures.showArmor = !VovaFeatures.showArmor; }
            return true;
        }
        return false;
    }

    private boolean rowHit(double mx, double my, int row) { int y = top + 80 + row * 34; return inside(mx, my, left + 17, y, left + 413, y + 27); }
    private boolean inside(double x, double y, int x1, int y1, int x2, int y2) { return x >= x1 && x <= x2 && y >= y1 && y <= y2; }
    private double clamp(double v, double min, double max) { return Math.max(min, Math.min(max, v)); }
    @Override public boolean isPauseScreen() { return false; }
}
