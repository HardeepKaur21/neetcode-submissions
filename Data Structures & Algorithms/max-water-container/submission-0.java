class Solution {
    public int maxArea(int[] heights) {
        int max = 0, i = 0, area = 0;

        int j = heights.length - 1;

        while (i < j) {
            area = Math.min(heights[i], heights[j]) * (j - i);

            if (heights[i] <= heights[j]) {
                i++;

            } else if (heights[i] > heights[j]) {
                j--;
            }

            if (area > max) {
                max = area;
            }
        }

        return max;
    }
}