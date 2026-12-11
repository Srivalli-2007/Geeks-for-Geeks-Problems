
import java.util.*;
class Solution {
    static ArrayList<Integer> subarraySum(int[] arr, int target) {

        ArrayList<Integer> res = new ArrayList<>();
        HashMap<Integer, Integer> hm = new HashMap<>();

        int sum = 0;
        int n = arr.length;

        hm.put(0, -1);

        for(int i = 0; i < n; i++) {

            sum += arr[i];

            int rem = sum - target;

            if(hm.containsKey(rem)) {

                res.add(hm.get(rem) + 2);
                res.add(i + 1);

                return res;
            }

            hm.putIfAbsent(sum, i);
        }
        res.add(-1);

        return res;
    }
}
