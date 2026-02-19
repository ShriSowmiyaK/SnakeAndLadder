package Handlers;

import java.util.Map;

import classes.Handler;

import java.util.HashMap;

public class SnakeHandler extends Handler {
    private final Map<Integer, Integer> snakes = new HashMap<>() {{
        put(17, 7);
        put(54, 34);
        put(62, 19);
        put(98, 79);
    }};

    @Override
    public int handle(int pos) {
        if (snakes.containsKey(pos)) {
            int down = snakes.get(pos);
            System.out.println("🐍 Oh no! Bit by a snake at " + pos + ". Sliding down to " + down);
            return down;
        }
        return (next != null) ? next.handle(pos) : pos;
    }
}