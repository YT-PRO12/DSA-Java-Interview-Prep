import java.util.Map;
import java.util.TreeMap;

class Solution {
    public boolean isNStraightHand(int[] hand, int groupSize) {
        if (groupSize <= 0 || hand.length % groupSize != 0) return false;
        TreeMap<Integer, Integer> counts = new TreeMap<>();
        for (int card : hand) counts.merge(card, 1, Integer::sum);

        while (!counts.isEmpty()) {
            int start = counts.firstKey();
            int copies = counts.get(start);
            for (int value = start; value < start + groupSize; value++) {
                int current = counts.getOrDefault(value, 0);
                if (current < copies) return false;
                if (current == copies) counts.remove(value);
                else counts.put(value, current - copies);
            }
        }
        return true;
    }
}
