
class Solution {
    public int distanceBetweenBusStops(int[] distance, int start, int destination) {
        int n = distance.length;
        int total = 0;
        int forwarddis = 0;

        for (int i = 0; i < n; i++) {
            total += distance[i];
        }
        int low = Math.min(start, destination);
        int high = Math.max(start, destination);
        for (int i = low; i < high; i++) {
            forwarddis += distance[i];
        }

        return Math.min(total - forwarddis, forwarddis);
    }
}
