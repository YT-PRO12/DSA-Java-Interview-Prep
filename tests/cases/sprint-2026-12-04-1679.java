import java.util.Random;
class RegressionTest {
    public static void main(String[] args) {
        Solution s=new Solution();
        assert s.maxOperations(new int[]{1,2,3,4},5)==2;
        assert s.maxOperations(new int[]{3,1,3,4,3},6)==1;
        assert s.maxOperations(new int[]{2,2,2,3,1,1,4,1},4)==2;
        assert s.maxOperations(new int[]{1,1,1,1},2)==2;
        assert s.maxOperations(new int[]{1,2,3},100)==0;
        Random r=new Random(1679);
        for(int t=0;t<700;t++){
            int[] a=new int[r.nextInt(11)];
            for(int i=0;i<a.length;i++)a[i]=1+r.nextInt(12);
            int k=2+r.nextInt(22);
            int[] original=a.clone();
            assert s.maxOperations(a,k)==brute(a,k,0);
            assert java.util.Arrays.equals(a,original);
        }
    }
    private static int brute(int[] a,int k,int mask){
        int first=-1;
        for(int i=0;i<a.length;i++)if((mask&(1<<i))==0){first=i;break;}
        if(first==-1)return 0;
        int best=brute(a,k,mask|(1<<first));
        for(int j=first+1;j<a.length;j++)
            if((mask&(1<<j))==0 && a[first]+a[j]==k)
                best=Math.max(best,1+brute(a,k,mask|(1<<first)|(1<<j)));
        return best;
    }
}
