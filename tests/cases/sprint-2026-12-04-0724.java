import java.util.Random;
class RegressionTest {
    public static void main(String[] args) {
        Solution s=new Solution();
        assert s.pivotIndex(new int[]{1,7,3,6,5,6})==3;
        assert s.pivotIndex(new int[]{1,2,3})==-1;
        assert s.pivotIndex(new int[]{2,1,-1})==0;
        assert s.pivotIndex(new int[]{0,0,0})==0;
        Random r=new Random(724);
        for(int t=0;t<1000;t++){
            int[] a=new int[r.nextInt(15)];
            for(int i=0;i<a.length;i++)a[i]=r.nextInt(21)-10;
            assert s.pivotIndex(a)==brute(a);
        }
    }
    private static int brute(int[] a){
        for(int i=0;i<a.length;i++){
            int left=0,right=0;
            for(int j=0;j<i;j++)left+=a[j];
            for(int j=i+1;j<a.length;j++)right+=a[j];
            if(left==right)return i;
        }
        return -1;
    }
}
