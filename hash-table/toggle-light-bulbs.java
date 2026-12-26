class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
       boolean[] on = new boolean[101];
        for (int i = 0; i < bulbs.size(); i++) {
            int num = bulbs.get(i);
            on[num] = !on[num];
        }
        List<Integer> ans = new ArrayList<>();
        for (int i = 1; i <= 100; i++) {
            if (on[i]) {
                ans.add(i);
            }
        }
        return ans;
    }
}