class Solution {

 private boolean allocationPosible(int[] nums, int k, int mid) {

        int studentsUsed = 1;
        long currentPages = 0;

        for (int bookPages : nums) {

            if (currentPages + bookPages <= mid) {
                currentPages += bookPages;
            } else {

                studentsUsed++;
                currentPages = bookPages;
            }

            if (studentsUsed > k) {
                return false;
            }
        }

        return true;
    }



    public int splitArray(int[] nums, int k) {
        
        
        int n = nums.length;

        if (k > n) {
            return -1;
        }

        int low = 0;
        int high = 0;

        for (int pages : nums) {
            low = Math.max(low, pages);
            high += pages;
        }

        int ans = 0;

        while (low <= high) {

            int mid = low + (high - low) / 2;

            if (allocationPosible(nums, k, mid)) {
                ans = mid;
                high = mid - 1;
            } else {
                low = mid + 1;
            }
        }

        return ans;
    }
}