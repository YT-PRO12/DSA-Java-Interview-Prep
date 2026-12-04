class Solution {
    public int[] relativeSortArray(int[] arr1, int[] arr2) {
        int[] frequency = new int[1001];
        for (int value : arr1) frequency[value]++;
        int[] result = new int[arr1.length];
        int index = 0;

        for (int value : arr2) {
            while (frequency[value]-- > 0) result[index++] = value;
        }
        for (int value = 0; value < frequency.length; value++) {
            while (frequency[value]-- > 0) result[index++] = value;
        }
        return result;
    }
}
