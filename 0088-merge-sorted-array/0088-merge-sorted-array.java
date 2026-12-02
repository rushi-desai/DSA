
class Solution {
    public void merge(int[] nums1, int m, int[] nums2, int n) {

        int len = m + n;
        int gap = (len / 2) + (len % 2);

        while (gap > 0) {

            int left = 0;
            int right = left + gap;

            while (right < len) {

                int leftVal = left < m
                    ? nums1[left] : nums2[left - m];

                int rightVal = right < m
                    ? nums1[right] : nums2[right - m];

                if (leftVal > rightVal) {

                    if (left < m && right < m) {
                        int temp = nums1[left];
                        nums1[left] = nums1[right];
                        nums1[right] = temp;

                    } else if (left < m && right >= m) {
                        int temp = nums1[left];
                        nums1[left] = nums2[right - m];
                        nums2[right - m] = temp;

                    } else {
                        int temp = nums2[left - m];
                        nums2[left - m] = nums2[right - m];
                        nums2[right - m] = temp;
                    }
                }

                left++;
                right++;
            }

            if (gap == 1) break;

            gap = (gap / 2) + (gap % 2);
        }

        for (int i = 0; i < n; i++) {
            nums1[m + i] = nums2[i];
        }
    }
}
