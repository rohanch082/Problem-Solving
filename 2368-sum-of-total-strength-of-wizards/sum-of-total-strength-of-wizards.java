import java.util.Stack;

class Solution {
    public int totalStrength(int[] strength) {
        int n = strength.length;
        long MOD = 1_000_000_007L;

        long[] P = new long[n + 1];
        long[] Q = new long[n + 2];
        int[] prev = new int[n];
        int[] next = new int[n];

        for (int i = 0; i < n; i++) {
            P[i + 1] = (P[i] + strength[i]) % MOD;
        }

        for (int i = 0; i <= n; i++) {
            Q[i + 1] = (Q[i] + P[i]) % MOD;
        }

        Stack<Integer> stack = new Stack<>();

        for (int i = 0; i < n; i++) {
            while (!stack.isEmpty() &&
                   strength[stack.peek()] >= strength[i]) {
                stack.pop();
            }

            prev[i] = stack.isEmpty() ? -1 : stack.peek();
            stack.push(i);
        }

        stack.clear();

        for (int i = n - 1; i >= 0; i--) {
            while (!stack.isEmpty() &&
                   strength[stack.peek()] > strength[i]) {
                stack.pop();
            }

            next[i] = stack.isEmpty() ? n : stack.peek();
            stack.push(i);
        }

        long ans = 0;

        for (int i = 0; i < n; i++) {
            long leftCount = i - prev[i];
            long rightCount = next[i] - i;

            long sumRight =
                (Q[next[i] + 1] - Q[i + 1] + MOD) % MOD;

            long sumLeft =
                (Q[i + 1] - Q[prev[i] + 1] + MOD) % MOD;

            long totalSubarraySums =
                (leftCount * sumRight - rightCount * sumLeft) % MOD;

            totalSubarraySums =
                (totalSubarraySums + MOD) % MOD;

            long contribution =
                (strength[i] * totalSubarraySums) % MOD;

            ans = (ans + contribution) % MOD;
        }

        return (int) ans;
    }
}