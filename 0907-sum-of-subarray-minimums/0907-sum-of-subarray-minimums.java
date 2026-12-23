import java.util.*;

class Solution {

    public int sumSubarrayMins(int[] arr) {

        int n = arr.length;

        int[] nsc = findnsc(arr);
        int[] psc = findpsc(arr);

        long total = 0;
        int mod = 1000000007;

        for (int i = 0; i < n; i++) {

            long left = i - psc[i];
            long right = nsc[i] - i;

            total = (total +
                    (left * right * arr[i]) % mod) % mod;
        }

        return (int) total;
    }

   
    public int[] findnsc(int[] arr) {

        int n = arr.length;
        int[] nsc = new int[n];

        Stack<Integer> st = new Stack<>();

        for (int i = n - 1; i >= 0; i--) {

            while (!st.isEmpty() &&
                   arr[st.peek()] >= arr[i]) {

                st.pop();
            }

            if (st.isEmpty()) {
                nsc[i] = n;
            } else {
                nsc[i] = st.peek();
            }

            st.push(i);
        }

        return nsc;
    }


    public int[] findpsc(int[] arr) {

        int n = arr.length;
        int[] psc = new int[n];

        Stack<Integer> st = new Stack<>();

        for (int i = 0; i < n; i++) {

            while (!st.isEmpty() &&
                   arr[st.peek()] > arr[i]) {

                st.pop();
            }

            if (st.isEmpty()) {
                psc[i] = -1;
            } else {
                psc[i] = st.peek();
            }

            st.push(i);
        }

        return psc;
    }
}