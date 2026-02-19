package Handlers;

import java.util.Map;

import classes.Handler;

import java.util.HashMap;

public class LadderHandler extends Handler {
    private final Map<Integer, Integer> ladders = new HashMap<>() {{
        put(4, 14);
        put(9, 31);
        put(21, 42);
        put(51, 67);
    }};

    @Override
    public int handle(int pos) {
        if (ladders.containsKey(pos)) {
            int up = ladders.get(pos);
            System.out.println("🪜 Great! Found a ladder at " + pos + ". Climbing to " + up);
            return up;
        }
        return (next != null) ? next.handle(pos) : pos;
    }
}