import java.util.Random;
class RegressionTest {
    public static void main(String[] args) {
        Solution s = new Solution();
        assert s.predictPartyVictory("RD") .equals("Radiant");
        assert s.predictPartyVictory("RDD").equals("Dire");
        assert s.predictPartyVictory("RRR").equals("Radiant");
        assert s.predictPartyVictory("DDD").equals("Dire");
        Random r=new Random(649);
        for(int trial=0;trial<500;trial++) {
            int n=1+r.nextInt(12); StringBuilder senate=new StringBuilder();
            for(int i=0;i<n;i++) senate.append(r.nextBoolean()?'R':'D');
            assert s.predictPartyVictory(senate.toString()).equals(brute(senate.toString()));
        }
    }
    private static String brute(String source) {
        char[] a=source.toCharArray();
        boolean[] active=new boolean[a.length];
        java.util.Arrays.fill(active,true);
        int remaining=a.length, cursor=0;
        while(true) {
            boolean hasR=false,hasD=false;
            for(int i=0;i<a.length;i++) if(active[i]) {
                if(a[i]=='R')hasR=true;else hasD=true;
            }
            if(!hasR)return "Dire";
            if(!hasD)return "Radiant";
            if(!active[cursor]){cursor=(cursor+1)%a.length;continue;}
            int target=cursor;
            do {target=(target+1)%a.length;} while(!active[target] || a[target]==a[cursor]);
            active[target]=false; remaining--;
            cursor=(cursor+1)%a.length;
        }
    }
}
