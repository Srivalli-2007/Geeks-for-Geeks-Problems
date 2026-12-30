@FunctionalInterface
interface Square{
    int square(int n);
}
class Solution {
    public static int square(int n) {
        // code here
        Square sqr=(a)->a*a;
        return sqr.square(n);
    }
}