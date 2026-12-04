import java.util.ArrayDeque;
import java.util.HashSet;
import java.util.Queue;
import java.util.Set;

class Solution {
    public int openLock(String[] deadends, String target) {
        Set<String> blocked = new HashSet<>();
        for (String deadend : deadends) blocked.add(deadend);
        if (blocked.contains("0000")) return -1;
        if ("0000".equals(target)) return 0;

        Queue<String> queue = new ArrayDeque<>();
        Set<String> visited = new HashSet<>();
        queue.offer("0000");
        visited.add("0000");
        int turns = 0;

        while (!queue.isEmpty()) {
            int size = queue.size();
            turns++;
            for (int i = 0; i < size; i++) {
                String state = queue.poll();
                for (int wheel = 0; wheel < 4; wheel++) {
                    char[] digits = state.toCharArray();
                    char original = digits[wheel];
                    digits[wheel] = original == '9' ? '0' : (char)(original + 1);
                    enqueue(new String(digits), target, blocked, visited, queue);
                    digits[wheel] = original == '0' ? '9' : (char)(original - 1);
                    enqueue(new String(digits), target, blocked, visited, queue);
                }
            }
            if (visited.contains(target)) return turns;
        }
        return -1;
    }

    private void enqueue(String next, String target, Set<String> blocked,
                         Set<String> visited, Queue<String> queue) {
        if (!blocked.contains(next) && visited.add(next)) queue.offer(next);
    }
}
