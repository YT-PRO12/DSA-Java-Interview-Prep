import java.util.Random;
class RegressionTest {
    public static void main(String[] args) {
        Solution s=new Solution();
        assert s.numberOfSubstrings("abc")==1;
        assert s.numberOfSubstrings("aaacb")==3;
        assert s.numberOfSubstrings("abcabc")==10;
        assert s.numberOfSubstrings("aaaa")==0;
        assert s.numberOfSubstrings("aabbcc")==4;
        Random r=new Random(1358);
        for(int t=0;t<1000;t++){
            int n=r.nextInt(16);StringBuilder b=new StringBuilder();
            for(int i=0;i<n;i++)b.append((char)('a'+r.nextInt(3)));
            String value=b.toString();
            assert s.numberOfSubstrings(value)==brute(value);
        }
    }
    private static int brute(String s){
        int total=0;
        for(int i=0;i<s.length();i++){
            boolean a=false,b=false,c=false;
            for(int j=i;j<s.length();j++){
                char ch=s.charAt(j);
                if(ch=='a')a=true;else if(ch=='b')b=true;else c=true;
                if(a&&b&&c)total++;
            }
        }
        return total;
    }
}
