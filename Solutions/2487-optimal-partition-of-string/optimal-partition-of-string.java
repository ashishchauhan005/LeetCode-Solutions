class Solution {
    public int partitionString(String s) {
        int partitions = 1;
        boolean[] seen = new boolean[26];

        for (int i = 0; i < s.length(); i++) {
            int idx = s.charAt(i) - 'a';
            if (seen[idx]) {
                // Character repeated in current substring: start a new partition
                partitions++;
                seen = new boolean[26];
            }
            seen[idx] = true;
        }

        return partitions;
    }
}