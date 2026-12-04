import java.util.Arrays;
import java.util.List;
class RegressionTest {
    public static void main(String[] args) {
        Solution s=new Solution();
        List<List<String>> a=s.suggestedProducts(
            new String[]{"mobile","mouse","moneypot","monitor","mousepad"},"mouse");
        assert a.equals(Arrays.asList(
            Arrays.asList("mobile","moneypot","monitor"),
            Arrays.asList("mobile","moneypot","monitor"),
            Arrays.asList("mouse","mousepad"),
            Arrays.asList("mouse","mousepad"),
            Arrays.asList("mouse","mousepad")));
        List<List<String>> b=s.suggestedProducts(new String[]{"havana"},"havana");
        assert b.size()==6&&b.get(0).equals(Arrays.asList("havana"));
        List<List<String>> c=s.suggestedProducts(new String[]{"abc","abd","bcd"},"az");
        assert c.get(0).equals(Arrays.asList("abc","abd"));
        assert c.get(1).isEmpty();
    }
}
