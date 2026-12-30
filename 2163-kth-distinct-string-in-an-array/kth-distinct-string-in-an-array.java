class Solution {
    public String kthDistinct(String[] arr, int k) {
        HashMap<String, Integer> map = new HashMap<>();

        // Step 1: Count frequency of each string
        for(int i = 0; i<arr.length; i++){
            if(map.containsKey(arr[i])){
                map.put(arr[i], map.get(arr[i]) + 1);
            }
            else{
                map.put(arr[i], 1);
            }
        }

        // Step 2: Find kth distinct string

        for(int i = 0; i<arr.length; i++){
            if(map.get(arr[i]) == 1){
                k--;

                if(k == 0){
                    return arr[i];
                }
            }
        }

        return "";
    }
}