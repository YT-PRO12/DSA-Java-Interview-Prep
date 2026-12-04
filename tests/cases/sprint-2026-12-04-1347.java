import java.util.Random;
class RegressionTest {
    public static void main(String[] args) {
        Solution s=new Solution();
        assert s.minSteps("bab","aba")==1;
        assert s.minSteps("leetcode","practice")==5;
        assert s.minSteps("anagram","mangaar")==0;
        assert s.minSteps("xxyyzz","xxyyzz")==0;
        Random r=new Random(1347);
        for(int t=0;t<800;t++){
            int n=r.nextInt(20);StringBuilder a=new StringBuilder(),b=new StringBuilder();
            for(int i=0;i<n;i++){a.append((char)('a'+r.nextInt(5)));b.append((char)('a'+r.nextInt(5)));}
            assert s.minSteps(a.toString(),b.toString())==brute(a.toString(),b.toString());
        }
    }
    private static int brute(String s,String t){
        int[] a=new int[26],b=new int[26];
        for(char c:s.toCharArray())a[c-'a']++;
        for(char c:t.toCharArray())b[c-'a']++;
        int total=0;for(int i=0;i<26;i++)total+=Math.max(0,a[i]-b[i]);
        return total;
    }
}
