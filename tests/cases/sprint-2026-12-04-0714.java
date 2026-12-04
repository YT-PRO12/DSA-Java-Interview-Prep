import java.util.Random;
class RegressionTest {
    public static void main(String[] args) {
        Solution s=new Solution();
        assert s.maxProfit(new int[]{1,3,2,8,4,9},2)==8;
        assert s.maxProfit(new int[]{1,3,7,5,10,3},3)==6;
        assert s.maxProfit(new int[]{5},2)==0;
        assert s.maxProfit(new int[]{9,8,7,6},1)==0;
        Random r=new Random(714);
        for(int t=0;t<500;t++){
            int[] p=new int[1+r.nextInt(8)];
            for(int i=0;i<p.length;i++)p[i]=r.nextInt(12);
            int fee=r.nextInt(6);
            assert s.maxProfit(p,fee)==brute(p,fee,0,false);
        }
    }
    private static int brute(int[] p,int fee,int day,boolean holding){
        if(day==p.length)return holding?Integer.MIN_VALUE/4:0;
        int best=brute(p,fee,day+1,holding);
        if(holding)best=Math.max(best,p[day]-fee+brute(p,fee,day+1,false));
        else best=Math.max(best,-p[day]+brute(p,fee,day+1,true));
        return best;
    }
}
