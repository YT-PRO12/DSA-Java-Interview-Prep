import java.util.Random;
class RegressionTest {
    public static void main(String[] args) {
        Solution s=new Solution();
        assert s.findNumberOfLIS(new int[]{1,3,5,4,7})==2;
        assert s.findNumberOfLIS(new int[]{2,2,2,2,2})==5;
        assert s.findNumberOfLIS(new int[]{1,2,3,4})==1;
        assert s.findNumberOfLIS(new int[]{4,3,2,1})==4;
        Random r=new Random(673);
        for(int t=0;t<500;t++){
            int[] a=new int[1+r.nextInt(12)];
            for(int i=0;i<a.length;i++)a[i]=r.nextInt(9);
            assert s.findNumberOfLIS(a)==brute(a);
        }
    }
    private static int brute(int[] a){
        int best=0,count=0;
        for(int mask=1;mask<(1<<a.length);mask++){
            int last=0,len=0;boolean valid=true,first=true;
            for(int i=0;i<a.length;i++)if((mask&(1<<i))!=0){
                if(!first&&a[i]<=last){valid=false;break;}
                last=a[i];first=false;len++;
            }
            if(valid){if(len>best){best=len;count=1;}else if(len==best)count++;}
        }
        return count;
    }
}
