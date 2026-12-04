class RegressionTest {
    public static void main(String[] args) {
        Solution s = new Solution();
        int[] known={0,1,1,2,3,5,8,13,21,34,55,89,144,233,377,610,987,1597,2584,4181,6765,10946,17711,28657,46368,75025,121393,196418,317811,514229,832040};
        for(int n=0;n<known.length;n++) assert s.fib(n)==known[n];
        for(int n=0;n<=20;n++) assert s.fib(n)==recursive(n);
    }
    private static int recursive(int n) {
        if(n<=1) return n;
        return recursive(n-1)+recursive(n-2);
    }
}
