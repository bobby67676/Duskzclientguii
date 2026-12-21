package io.duskz.client;

import net.minecraft.client.Minecraft;
import org.lwjgl.glfw.GLFW;
import java.util.ArrayDeque;
import java.util.Deque;

final class ClickTracker {
    private final Deque<Long> clicks = new ArrayDeque<>();
    private boolean wasDown;
    void tick(Minecraft client) {
        long window = client.getWindow().getWindow();
        boolean down = GLFW.glfwGetMouseButton(window, GLFW.GLFW_MOUSE_BUTTON_LEFT) == GLFW.GLFW_PRESS;
        long now = System.currentTimeMillis();
        if (down && !wasDown && client.screen == null) clicks.addLast(now);
        wasDown = down;
        while (!clicks.isEmpty() && now - clicks.peekFirst() > 1000L) clicks.removeFirst();
    }
    int getCps() { return clicks.size(); }
}
