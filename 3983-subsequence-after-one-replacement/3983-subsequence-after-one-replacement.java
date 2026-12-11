class Solution {
    public boolean canMakeSubsequence(String s, String t) {
        int n = s.length();
        int m = t.length();
        if (n > m) {
            return false;
        }

        int[] prefEnd = new int[n];
        int j = 0;
        for (int i = 0; i < n; i++) {
            while (j < m && t.charAt(j) != s.charAt(i)) {
                j++;
            }
            if (j == m) {
                prefEnd[i] = -1;
            } else {
                prefEnd[i] = j;
                j++;
            }
        }

        if (prefEnd[n - 1] != -1) {
            return true;
        }

        int[] suffStart = new int[n];
        j = m - 1;
        for (int i = n - 1; i >= 0; i--) {
            while (j >= 0 && t.charAt(j) != s.charAt(i)) {
                j--;
            }
            if (j < 0) {
                suffStart[i] = -1;
            } else {
                suffStart[i] = j;
                j--;
            }
        }

        for (int idx = 0; idx < n; idx++) {
            int prevEnd = (idx == 0) ? -1 : prefEnd[idx - 1];
            int nextStart = (idx == n - 1) ? m : suffStart[idx + 1];

            if (idx > 0 && prevEnd == -1) {
                continue;
            }
            if (idx < n - 1 && nextStart == -1) {
                continue;
            }

            if (nextStart - prevEnd >= 2) {
                return true;
            }
        }

        return false;
    }
}
