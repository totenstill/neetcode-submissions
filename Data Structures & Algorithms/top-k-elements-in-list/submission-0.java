class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        HashMap<Integer, Integer> frekans = new HashMap<>();
        List<Integer>[] bucket = new List[nums.length + 1];
        for(int num: nums){
            if(frekans.containsKey(num)){
                frekans.put(num,frekans.get(num)+1);
            }
            else frekans.put(num,1);
        }
        for (Map.Entry<Integer, Integer> entry : frekans.entrySet()){
            int num = entry.getKey();
            int freq = entry.getValue();

            if (bucket[freq] == null) {
                bucket[freq] = new ArrayList<>();
            }
            bucket[freq].add(num);
        }
        int[] result = new int[k];
        int index = 0;
        for (int i = nums.length; i >= 0; i--) {
            if (bucket[i] != null) {
                for (int num : bucket[i]) {
                    result[index] = num;
                    index++;
                    if (index == k) {
                        return result;
                    }
                }
            }
        }
        return result;
    }
}
