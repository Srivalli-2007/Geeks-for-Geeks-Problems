
import java.util.*;

class Solution {
    public int longestSubarray(int[] arr, int k) {

        HashMap<Long, Integer> hm = new HashMap<>();

        long sum = 0;
        int maxLen = 0;

        for(int i = 0; i < arr.length; i++) {

            sum += arr[i];

            if(sum == k) {
                maxLen = i + 1;
            }

            long rem = sum - k;

            if(hm.containsKey(rem)) {
                int len = i - hm.get(rem);
                maxLen = Math.max(maxLen, len);
            }

            hm.putIfAbsent(sum, i);
        }

        return maxLen;
    }
}
