import java.util.Arrays;

class Solution {
    public int findContentChildren(int[] greed, int[] cookies) {
        int[] g = greed.clone();
        int[] s = cookies.clone();
        Arrays.sort(g);
        Arrays.sort(s);
        int child = 0;
        for (int cookie : s) {
            if (child < g.length && cookie >= g[child]) child++;
        }
        return child;
    }
}
