import java.util.Random;
class RegressionTest {
    public static void main(String[] args) {
        Solution s = new Solution();
        assert s.findContentChildren(new int[]{1,2,3}, new int[]{1,1}) == 1;
        assert s.findContentChildren(new int[]{1,2}, new int[]{1,2,3}) == 2;
        assert s.findContentChildren(new int[]{5}, new int[]{1,2,3}) == 0;
        assert s.findContentChildren(new int[]{}, new int[]{1}) == 0;
        Random r = new Random(455);
        for (int trial = 0; trial < 500; trial++) {
            int[] g = new int[r.nextInt(7)], c = new int[r.nextInt(7)];
            for (int i=0;i<g.length;i++) g[i]=1+r.nextInt(7);
            for (int i=0;i<c.length;i++) c[i]=1+r.nextInt(7);
            assert s.findContentChildren(g,c) == brute(g,c,0,0);
        }
    }
    private static int brute(int[] g,int[] c,int child,int mask) {
        if(child==g.length) return 0;
        int best=brute(g,c,child+1,mask);
        for(int i=0;i<c.length;i++) if((mask&(1<<i))==0 && c[i]>=g[child])
            best=Math.max(best,1+brute(g,c,child+1,mask|(1<<i)));
        return best;
    }
}
