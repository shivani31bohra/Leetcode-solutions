import java.util.Arrays;

class Solution {
    public int[] asteroidCollision(int[] asteroids) {
        int[] stack = new int[asteroids.length];
        int top = -1; // Index of current stack top

        for (int ast : asteroids) {
            boolean alive = true;

            while (alive && ast < 0 && top >= 0 && stack[top] > 0) {
                if (stack[top] < -ast) {
                    top--; // Pop smaller right-moving asteroid
                } else if (stack[top] == -ast) {
                    top--; // Both explode
                    alive = false;
                } else {
                    alive = false; // Current asteroid explodes
                }
            }

            if (alive) {
                stack[++top] = ast;
            }
        }

        return Arrays.copyOf(stack, top + 1);
    }
}