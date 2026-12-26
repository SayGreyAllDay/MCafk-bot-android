package app.afkbot;

public final class MovementTest {
    private static int passed;

    private static void check(String name, boolean ok) {
        System.out.println((ok ? "PASS " : "FAIL ") + name);
        if (ok) passed++;
    }

    public static void main(String[] args) {
        double up = 0;
        for (int i = 0; i < 20; i++) up = Bot.bubbleColumnPush(up, false);
        check("bubble columns accelerate the player upward", up > 0.5 && up <= 0.7);

        double down = 0;
        for (int i = 0; i < 20; i++) down = Bot.bubbleColumnPush(down, true);
        check("magma bubble columns push down with a vanilla-style cap", down == -0.3);

        check("sprinting in water accelerates faster than ordinary swimming",
                Bot.movementAcceleration(true, false, true, 0.13, 0.6)
                        > Bot.movementAcceleration(true, false, false, 0.1, 0.6));
        check("normal ground acceleration is unchanged",
                Math.abs(Bot.movementAcceleration(false, true, false, 0.1, 0.6)
                        - 0.1 * (0.21600002 / (0.6 * 0.6 * 0.6))) < 1e-12);

        float[] button = {0.3125f, 0.375f, 0.875f, 0.6875f, 0.625f, 1};
        float[] target = GameRay.touchBox(button);
        check("small button/lever hitboxes expand to a usable touch target",
                target[3] - target[0] >= 0.5f && target[4] - target[1] >= 0.5f
                        && target[0] >= 0 && target[1] >= 0 && target[2] >= 0
                        && target[3] <= 1 && target[4] <= 1 && target[5] <= 1);
        check("expanded hitboxes do not mutate the rendered outline", button[0] == 0.3125f && button[2] == 0.875f);

        System.out.println("DONE: " + passed + " passed, " + (6 - passed) + " failed");
        if (passed != 6) System.exit(1);
    }
}
