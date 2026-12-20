class Solution {
    public int maxArea(int[] height) {
        int l = 0, r = height.length - 1, maxWater = 0;
        while (l < r) {
            System.out.println(l + " " + r);
            maxWater = Math.max(maxWater, Math.min(height[l], height[r]) * (r-l));
            if (height[l] < height[r]) l++;
            else if (height[l] == height[r]) {
                l++;
                r--;
            }
            else r--;
        }
        return maxWater;
    }
}