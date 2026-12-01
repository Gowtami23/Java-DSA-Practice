class Solution {
    public int findMirrorException(int[] nums) {
        boolean[] present = new boolean[101];
        for (int num : nums) {
            present[num] = true;
        }
        for (int num : nums) {
            int temp = num;
            int reverse = 0;
            while (temp > 0) {
                int digit = temp % 10;
                reverse = reverse * 10 + digit;
                temp /= 10;
            }
            if (!present[reverse]) {
                return num;
            }
        }

        return -1;
    }
} 