package ru.vova.client;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.DeltaTracker;
import net.minecraft.world.entity.player.Player;
import org.lwjgl.glfw.GLFW;

public final class VovaHud {
    private static final int PANEL = 0xD9151022;
    private static final int PURPLE = 0xFFB56CFF;
    private static final int WHITE = 0xFFF4EEFF;
    private static final int MUTED = 0xFFB9AFC5;
    private static final int ACTIVE = 0xFF79E6B2;

    private VovaHud() {}

    public static void render(GuiGraphics g, DeltaTracker tickCounter) {
        Minecraft mc = Minecraft.getInstance();
        if (mc.options.hideGui || mc.player == null || mc.level == null) return;
        Player p = mc.player;
        int x = 10, y = 10, w = 166;
        int rows = (VovaFeatures.showFps ? 1 : 0) + (VovaFeatures.showVitals ? 1 : 0)
            + (VovaFeatures.showArmor ? 1 : 0) + (VovaFeatures.showCoordinates ? 1 : 0);
        int h = 29 + rows * 14 + (VovaFeatures.showKeystrokes ? 30 : 0);
        g.fill(x, y, x + w, y + h, PANEL);
        g.fill(x, y, x + 3, y + h, PURPLE);
        g.drawString(mc.font, "VOVA CLIENT", x + 10, y + 8, PURPLE, false);
        int lineY = y + 25;
        if (VovaFeatures.showFps) {
            drawRow(g, mc, x, lineY, "FPS", Integer.toString(mc.getFps())); lineY += 14;
        }
        if (VovaFeatures.showVitals) {
            drawRow(g, mc, x, lineY, "HEALTH", String.format(java.util.Locale.ROOT, "%.1f", p.getHealth())); lineY += 14;
        }
        if (VovaFeatures.showArmor) {
            drawRow(g, mc, x, lineY, "ARMOR", Integer.toString(p.getArmorValue())); lineY += 14;
        }
        if (VovaFeatures.showCoordinates) {
            String coords = String.format(java.util.Locale.ROOT, "XYZ %.0f / %.0f / %.0f", p.getX(), p.getY(), p.getZ());
            g.drawString(mc.font, coords, x + 10, lineY, WHITE, false);
            lineY += 14;
        }
        if (VovaFeatures.showKeystrokes) {
            long window = mc.getWindow().getWindow();
            String keys = key(window, GLFW.GLFW_KEY_W, "W") + "  "
                + key(window, GLFW.GLFW_KEY_A, "A") + "  "
                + key(window, GLFW.GLFW_KEY_S, "S") + "  "
                + key(window, GLFW.GLFW_KEY_D, "D");
            g.drawString(mc.font, "KEYS  " + keys, x + 10, lineY + 2, ACTIVE, false);
        }
    }

    private static String key(long window, int code, String label) {
        return GLFW.glfwGetKey(window, code) == GLFW.GLFW_PRESS ? "[" + label + "]" : label;
    }

    private static void drawRow(GuiGraphics g, Minecraft mc, int x, int y, String label, String value) {
        g.drawString(mc.font, label, x + 10, y, MUTED, false);
        g.drawString(mc.font, value, x + 126, y, WHITE, false);
    }
}
