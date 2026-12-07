
import java.util.Arrays;

class Solution {
    public int findRadius(int[] houses, int[] heaters) {

        Arrays.sort(houses);
        Arrays.sort(heaters);

        int radius = 0;

        for (int house : houses) {

            int index = Arrays.binarySearch(heaters, house);

            if (index >= 0) {
                continue;
            }

            index = -index - 1;

            int left = Integer.MAX_VALUE;
            int right = Integer.MAX_VALUE;

            if (index > 0) {
                left = house - heaters[index - 1];
            }

            if (index < heaters.length) {
                right = heaters[index] - house;
            }

            int minDistance = Math.min(left, right);

            radius = Math.max(radius, minDistance);
        }

        return radius;
    }
}
