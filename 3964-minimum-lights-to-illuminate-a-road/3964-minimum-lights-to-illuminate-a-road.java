
class Solution {
    public int minLights(int[] lights) {

        int n = lights.length;
        int[] diff = new int[n + 1];

        // Mark the ranges illuminated by existing bulbs
        for (int i = 0; i < n; i++) {

            int v = lights[i];

            if (v > 0) {
                int l = Math.max(0, i - v);
                int r = Math.min(n - 1, i + v);

                diff[l]++;
                diff[r + 1]--;
            }
        }

        int sum = 0;
        int cnt = 0;
        int ans = 0;

        // Find consecutive unilluminated positions
        for (int i = 0; i < n; i++) {

            sum += diff[i];

            if (sum == 0) {
                cnt++;
            } 
            else {
                ans += (cnt + 2) / 3;
                cnt = 0;
            }
        }

        ans += (cnt + 2) / 3;

        return ans;
    }
}
