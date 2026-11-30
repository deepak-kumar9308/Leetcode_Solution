import java.util.HashMap;

class Solution {
    public int sumOfUnique(int[] nums) {
        HashMap<Integer, Integer> map = new HashMap<>();
        for (int n : nums) {
            map.put(n, map.getOrDefault(n, 0) + 1);
        }
        int sum = 0;
        for (int n : nums) {
            if (map.get(n) == 1) {
                sum += n;
                map.put(n, 0); 
            }
        }
        return sum;
    }
}