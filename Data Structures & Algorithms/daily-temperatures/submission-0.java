class Solution {
    public int[] dailyTemperatures(int[] temperatures) {
        List<Integer> temp = new ArrayList<>();
        int n = temperatures.length;
        for(int i = 0; i < n; i++){
            int currTemp = temperatures[i];
            int count = 0;
            for(int j = i + 1; j < n; j++){
                if(temperatures[j] > temperatures[i]){
                    count = j - i;
                    break;
                }
                
            }
            temp.add(count);
        }

        // System.out.println(temp);

        int[] result = new int[n];
        for(int i = 0; i < n; i++){
            result[i] = temp.get(i);
        }

        return result;
    }
}
