class Solution {
    public int carFleet(int target, int[] position, int[] speed) {
        int n = position.length;
        Integer[][] cars = new Integer[n][2];
        for (int i = 0; i < n; i++) {
            cars[i] = new Integer[]{position[i], speed[i]};
        }
        Arrays.sort(cars, (a, b) -> b[0].compareTo(a[0]));
        
        int fleets = 0;
        double maxTime = 0;
        
        for (Integer[] car : cars) {
            double time = (double) (target - car[0]) / car[1];
            if (time > maxTime) {
                fleets++;
                maxTime = time;
            }
        }
        
        return fleets;
    }
}