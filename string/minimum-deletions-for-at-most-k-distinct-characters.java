class Solution {
    public int minDeletion(String s, int k) {
   int[] arr = new int[26];
        for (int i = 0; i < s.length(); i++) {
            arr[s.charAt(i) - 'a']++;
        }
        int count = 0;
        int distinct = 0;
        for (int i = 0; i < 26; i++) {
            if (arr[i] > 0) {
                distinct++;
            }
        }
        while (distinct > k) {
            int min = Integer.MAX_VALUE;
            int index = -1;
            for (int i = 0; i < 26; i++) {
                if (arr[i] > 0 && arr[i] < min) {
                    min = arr[i];
                    index = i;
                }
            }
            count += min;
            arr[index] = 0;
            distinct--;
        }
        return count;
    }
}