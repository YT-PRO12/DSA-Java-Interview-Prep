class Solution {
    public int minDominoRotations(int[] tops, int[] bottoms) {
        int first = rotationsFor(tops, bottoms, tops[0]);
        if (first != -1) return first;
        return rotationsFor(tops, bottoms, bottoms[0]);
    }

    private int rotationsFor(int[] tops, int[] bottoms, int target) {
        int rotateTop = 0;
        int rotateBottom = 0;
        for (int i = 0; i < tops.length; i++) {
            if (tops[i] != target && bottoms[i] != target) return -1;
            if (tops[i] != target) rotateTop++;
            if (bottoms[i] != target) rotateBottom++;
        }
        return Math.min(rotateTop, rotateBottom);
    }
}
