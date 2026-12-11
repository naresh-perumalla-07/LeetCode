class Solution {
    public int minimumPairRemoval(int[] nums) {
        ArrayList<Integer> list = new ArrayList<>();
        for (int a : nums) list.add(a);

        int cnt = 0;
        while (!isNonDecreasing(list)) {
            int min = Integer.MAX_VALUE;
            int idx = 0;
            int n = list.size();

            for (int i = 0; i < n - 1; i++) {
                int val = list.get(i) + list.get(i + 1);
                if (val < min) {
                    min = val;
                    idx = i;
                }
            }

            list.set(idx, min);
            list.remove(idx + 1);
            cnt++;
        }

        return cnt;
    }

    private boolean isNonDecreasing(ArrayList<Integer> list) {
        for (int i = 1; i < list.size(); i++) {
            if (list.get(i) < list.get(i - 1)) return false;
        }
        return true;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna