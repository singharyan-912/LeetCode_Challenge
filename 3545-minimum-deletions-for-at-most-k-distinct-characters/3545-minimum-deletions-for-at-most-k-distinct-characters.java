class Solution {
    public int minDeletion(String s, int k) {
        int n = s.length();
        HashMap<Character, Integer> map = new HashMap<>();

        for (int i = 0; i < n; i++) {
            map.put(s.charAt(i), map.getOrDefault(s.charAt(i), 0) + 1);
        }

        int size = map.size();
        if (size <= k)
            return 0;

        List<Integer> freqs = new ArrayList<>(map.values());
        Collections.sort(freqs);

        int deletions = 0;
        int toRemove = size - k;

        for (int i = 0; i < toRemove; i++) {
            deletions += freqs.get(i);
        }

        return deletions;
    }
}
