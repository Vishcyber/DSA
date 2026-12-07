class Solution {
    public int findRadius(int[] houses, int[] heaters) {
        Arrays.sort(heaters);
        int ans = 0;

        for (int house : houses) {
            int min = Integer.MAX_VALUE;

            for (int heater : heaters) {
                min = Math.min(min, Math.abs(house - heater));
            }

            ans = Math.max(ans, min);
        }

        return ans;
    }
}
