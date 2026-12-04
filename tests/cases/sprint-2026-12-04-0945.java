import java.util.Arrays;
import java.util.Random;
class RegressionTest {
    public static void main(String[] args) {
        Solution s=new Solution();
        assert s.minIncrementForUnique(new int[]{1,2,2})==1;
        assert s.minIncrementForUnique(new int[]{3,2,1,2,1,7})==6;
        assert s.minIncrementForUnique(new int[]{0,0,0})==3;
        assert s.minIncrementForUnique(new int[]{1,2,3})==0;
        Random r=new Random(945);
        for(int t=0;t<800;t++){
            int[] a=new int[r.nextInt(10)];
            for(int i=0;i<a.length;i++)a[i]=r.nextInt(8);
            assert s.minIncrementForUnique(a)==brute(a);
        }
    }
    private static int brute(int[] input){
        int[] a=input.clone();Arrays.sort(a);
        int next=0,moves=0;
        for(int v:a){int assigned=Math.max(v,next);moves+=assigned-v;next=assigned+1;}
        return moves;
    }
}
