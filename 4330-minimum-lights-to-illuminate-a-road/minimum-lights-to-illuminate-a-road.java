class Solution {
    public int minLights(int[] lights) {
        int n = lights.length;
        int[] diff = new int[n + 1];

        // Mark ranges covered by existing bulbs
        for (int i = 0; i < n; i++) {
            if (lights[i] > 0) {
                int left = Math.max(0, i - lights[i]);
                int right = Math.min(n - 1, i + lights[i]);

                diff[left]++;
                diff[right + 1]--;
            }
        }

        int count = 0;
        int sum = 0;

        // Greedy approach
        for (int i = 0; i < n; ) {
            sum += diff[i];

            if (sum > 0) {
                i++;
            } else {
                count++;

                // Skip the next two positions
                // while maintaining prefix sum
                for (int j = i + 1; j < i + 3 && j < n; j++) {
                    sum += diff[j];
                }

                i += 3;
            }
        }

        return count;
    }
}