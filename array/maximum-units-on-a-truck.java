class Solution {
    public int maximumUnits(int[][] boxTypes, int truckSize) {
        int total = 0;
        for (int i = 0; i < boxTypes.length; i++) {
            for (int j = i + 1; j < boxTypes.length; j++) {
                if (boxTypes[i][1] < boxTypes[j][1]) {
                    int[] temp = boxTypes[i];
                    boxTypes[i] = boxTypes[j];
                    boxTypes[j] = temp;
                }
            }
        }
        for (int i = 0; i < boxTypes.length; i++) {
            int take = Math.min(boxTypes[i][0], truckSize);
            total += take * boxTypes[i][1];
            truckSize -= take;
            if (truckSize == 0)
                break;
        }
        return total;
    }
}