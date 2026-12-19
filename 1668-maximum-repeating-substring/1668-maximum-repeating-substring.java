class Solution {
    int matchRun(String s, String w, int i, int j, int b, int k) {
        if (i < 0)
            return k;
        if (s.charAt(i) == w.charAt(j)) {
            if (j == 0) {
                return matchRun(s, w, i - 1, b, b, k + 1);
            }
            return matchRun(s, w, i - 1, j - 1, b, k);
        }
        return k;
    }

    int solve(String s, String w, int end, int b, int best) {
        if (end < b)
            return best;
        int k = matchRun(s, w, end, b, b, 0);
        return solve(s, w, end - 1, b, Math.max(best, k));
    }

    public int maxRepeating(String sequence, String word) {
        int m = sequence.length();
        int n = word.length();
        if (n > m)
            return 0;
        return solve(sequence, word, m - 1, n - 1, 0);
    }
}
