class Solution {
    public int findMirrorException(int[] nums) {
        int n = nums.length;

        for (int i = 0; i < n; i++) {
            int temp = nums[i];
            int rev = 0;
            // Reverse the number
            while (temp > 0) {
                int last = temp % 10;
                rev = rev * 10 + last;
                temp = temp / 10;
            }
            boolean found = false;

            // Check whether reverse exists in array
            for (int j = 0; j < n; j++) {
                if (nums[j] == rev) {
                    found = true;
                    break;
                }
            }
            // If reverse is not present
            if (!found) {
                return nums[i];
            }
        }
        return -1;
    }
}