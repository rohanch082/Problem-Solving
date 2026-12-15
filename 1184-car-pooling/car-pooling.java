class Solution {
    public boolean carPooling(int[][] trips, int capacity) {
        int[] diff = new int[1001];

        for (int[] trip : trips) {
            int passengers = trip[0];
            int from = trip[1];
            int to = trip[2];

            diff[from] += passengers;
            diff[to] -= passengers;
        }
        int p = 0; // p -> No of current Passengers
        for (int i = 0; i < 1001; i++) {
            p += diff[i];

            if (p > capacity) {
                return false;
            }
        }
        return true;
    }
}