import java.util.Random;
class RegressionTest {
    public static void main(String[] args) {
        Solution s=new Solution();
        assert s.minCostClimbingStairs(new int[]{10,15,20})==15;
        assert s.minCostClimbingStairs(new int[]{1,100,1,1,1,100,1,1,100,1})==6;
        assert s.minCostClimbingStairs(new int[]{5,5})==5;
        Random r=new Random(746);
        for(int t=0;t<800;t++){
            int[] a=new int[2+r.nextInt(15)];
            for(int i=0;i<a.length;i++)a[i]=r.nextInt(30);
            assert s.minCostClimbingStairs(a)==brute(a);
        }
    }
    private static int brute(int[] cost){
        int[] dp=new int[cost.length+1];
        for(int i=2;i<=cost.length;i++)
            dp[i]=Math.min(dp[i-1]+cost[i-1],dp[i-2]+cost[i-2]);
        return dp[cost.length];
    }
}
