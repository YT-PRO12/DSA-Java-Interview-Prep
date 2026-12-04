import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

class Solution {
    public List<List<String>> suggestedProducts(String[] products, String searchWord) {
        String[] sorted = products.clone();
        Arrays.sort(sorted);
        List<List<String>> answer = new ArrayList<>();
        StringBuilder prefix = new StringBuilder();
        int start = 0;

        for (int i = 0; i < searchWord.length(); i++) {
            prefix.append(searchWord.charAt(i));
            start = lowerBound(sorted, prefix.toString(), start);
            List<String> suggestions = new ArrayList<>();
            for (int j = start; j < sorted.length && j < start + 3; j++) {
                if (!sorted[j].startsWith(prefix.toString())) break;
                suggestions.add(sorted[j]);
            }
            answer.add(suggestions);
        }
        return answer;
    }

    private int lowerBound(String[] products, String prefix, int low) {
        int high = products.length;
        while (low < high) {
            int mid = low + (high - low) / 2;
            if (products[mid].compareTo(prefix) < 0) low = mid + 1;
            else high = mid;
        }
        return low;
    }
}
