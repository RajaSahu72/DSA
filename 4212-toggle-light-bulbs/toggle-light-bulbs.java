class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {

        // Step 1: Toggle each bulb
        boolean light[] = new boolean[101];
        for(int i = 0; i<bulbs.size(); i++){
            int num = bulbs.get(i);
            light[num] = !light[num];
        }

        // Step 2: Store bulbs that are ON
        List<Integer> ans = new ArrayList<>();
        for(int i = 1; i<=100; i++){
            if(light[i]){
                ans.add(i);
            }
        }

        return ans;

    }
}