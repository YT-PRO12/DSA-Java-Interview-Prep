import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;
import java.util.Queue;

class Solution {
    public int[] findOrder(int numCourses, int[][] prerequisites) {
        if (numCourses < 0 || prerequisites == null) {
            throw new IllegalArgumentException("Invalid course graph");
        }

        List<List<Integer>> graph = new ArrayList<>(numCourses);
        for (int course = 0; course < numCourses; course++) {
            graph.add(new ArrayList<>());
        }

        int[] indegree = new int[numCourses];
        for (int[] prerequisite : prerequisites) {
            if (prerequisite == null || prerequisite.length != 2) {
                throw new IllegalArgumentException("Each prerequisite must contain two course IDs");
            }

            int course = prerequisite[0];
            int required = prerequisite[1];
            if (course < 0 || course >= numCourses ||
                required < 0 || required >= numCourses) {
                throw new IllegalArgumentException("Prerequisite course ID is out of range");
            }

            graph.get(required).add(course);
            indegree[course]++;
        }

        Queue<Integer> ready = new ArrayDeque<>();
        for (int course = 0; course < numCourses; course++) {
            if (indegree[course] == 0) {
                ready.offer(course);
            }
        }

        int[] order = new int[numCourses];
        int completed = 0;
        while (!ready.isEmpty()) {
            int course = ready.poll();
            order[completed++] = course;

            for (int next : graph.get(course)) {
                indegree[next]--;
                if (indegree[next] == 0) {
                    ready.offer(next);
                }
            }
        }

        return completed == numCourses ? order : new int[0];
    }
}
