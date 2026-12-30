class Solution {
    public double streamAverage(int[] arr) {
        // code here
        return Arrays.stream(arr).average().getAsDouble();
    }

    public int streamMin(int[] arr) {
        // code here
        return Arrays.stream(arr).min().getAsInt();
    }
    
    public int streamMax(int[] arr) {
        // code here
        return Arrays.stream(arr).max().getAsInt();
    }
        
    public int streamSum(int[] arr) {
        // code here
        return Arrays.stream(arr).sum();
    }

    public int streamFilter(int[] arr) {
        // code here
        return Arrays.stream(arr).filter(a->a%2!=0).max().orElse(-1);
    }
}