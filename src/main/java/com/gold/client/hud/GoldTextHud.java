package com.gold.client.hud;

import meteordevelopment.meteorclient.MeteorClient;
import meteordevelopment.meteorclient.gui.WidgetScreen;
import meteordevelopment.meteorclient.systems.hud.Hud;
import meteordevelopment.meteorclient.systems.hud.HudElement;
import meteordevelopment.meteorclient.systems.hud.HudElementInfo;
import meteordevelopment.meteorclient.systems.hud.HudRenderer;
import meteordevelopment.meteorclient.utils.render.color.Color;

/**
 * "Gold Client" label with a gold gradient, a sweeping highlight and a bounce-in animation that plays when the
 * element first shows up and every time a Meteor GUI / HUD editor screen opens.
 * Add it from the HUD editor and drag it to the bottom of the screen.
 */
public class GoldTextHud extends HudElement {
    public static final HudElementInfo<GoldTextHud> INFO =
        new HudElementInfo<>(Hud.GROUP, "gold-addon-text", "Shows a shimmering gold 'Gold Client' label.", GoldTextHud::new);

    private static final String TEXT = "Gold Client";

    private long startedAt = -1;
    private boolean wasOpen;

    public GoldTextHud() {
        super(INFO);
    }

    private static int lerp(int a, int b, double f) {
        return (int) (a + (b - a) * Math.max(0, Math.min(1, f)));
    }

    private static double easeOutBack(double t) {
        double c1 = 1.70158, c3 = c1 + 1, u = t - 1;
        return 1 + c3 * u * u * u + c1 * u * u;
    }

    @Override
    public void render(HudRenderer renderer) {
        long now = System.nanoTime();
        boolean open = MeteorClient.mc.gui.screen() instanceof WidgetScreen;
        if (startedAt < 0 || (open && !wasOpen)) startedAt = now;
        wasOpen = open;

        int n = TEXT.length();
        double[] adv = new double[n];
        double total = 0;
        for (int i = 0; i < n; i++) {
            adv[i] = renderer.textWidth(String.valueOf(TEXT.charAt(i)), true);
            total += adv[i];
        }
        double height = renderer.textHeight(true);
        setSize(total, height);

        double time = now / 1.0e9;
        double ms = (now - startedAt) / 1.0e6;
        double sweep = (time * 0.55) % 1.8 - 0.4;
        double cx = x;

        for (int i = 0; i < n; i++) {
            String ch = String.valueOf(TEXT.charAt(i));
            double px = cx;
            cx += adv[i];
            if (ch.isBlank()) continue;

            // Each letter pops up from below with a small overshoot, one after the other.
            double t = Math.max(0, Math.min(1, (ms - i * 45.0) / 450.0));
            double lift = (1.0 - easeOutBack(t)) * height * 0.9;
            int alpha = (int) (255 * Math.min(1, t * 2));

            double pos = (double) i / Math.max(1, n - 1);
            double wave = 0.5 + 0.5 * Math.sin((time * 0.35 + pos) * Math.PI * 2);
            int r = lerp(176, 255, wave), g = lerp(120, 224, wave), b = lerp(12, 110, wave);
            double hl = Math.max(0, 1 - Math.abs(pos - sweep) * 5.0);
            r = lerp(r, 255, hl); g = lerp(g, 250, hl); b = lerp(b, 225, hl);

            renderer.text(ch, px, y + lift, new Color(r, g, b, alpha), true);
        }
    }
}
