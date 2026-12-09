class Solution {
    public int carFleet(int target, int[] position, int[] speed) {
        int n = position.length;

        // 1. glue each car's position and speed into one row
        int[][] cars = new int[n][2];
        for (int i = 0; i < n; i++) {
            cars[i][0] = position[i];
            cars[i][1] = speed[i];
        }

        // 2. sort rows by position, closest to the target first
        Arrays.sort(cars, (a, b) -> b[0] - a[0]);

        // 3. the stack holds one arrival time per fleet (top = the fleet right ahead)
        Deque<Double> stack = new ArrayDeque<>();
        for (int[] car : cars) {
            double time = (double) (target - car[0]) / car[1];
            if (stack.isEmpty() || time > stack.peek()) {
                stack.push(time);       // can't catch the fleet ahead: new fleet
            }
            // otherwise time <= the fleet ahead, so it joins it and nothing is added
        }

        return stack.size();
    }
}