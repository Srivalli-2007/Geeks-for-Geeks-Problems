class Solution {
    public static int subArraySum(int[] arr, int k) {
        // code here
        int n=arr.length;
        HashMap<Integer,Integer> hm=new HashMap<>();
        int sum=0,count=0;
        hm.put(0,1);
        for(int i=0;i<n;i++){
            sum+=arr[i];
            int rem=sum-k;
            if(hm.containsKey(rem)){
                count+=hm.get(rem);
            }
            hm.put(sum,hm.getOrDefault(sum,0)+1);
        }
        return count;
    }
}
