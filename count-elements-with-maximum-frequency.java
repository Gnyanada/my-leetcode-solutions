class Solution {
    public int maxFrequencyElements(int[] nums) {
        int[] freq = new int[101];
        int max = 0, count = 0;

        for (int num : nums) {
            freq[num]++;
            max = Math.max(max, freq[num]);
        }

        for (int f : freq) {
            if (f == max)
                count += f;
        }

        return count;
    }
}