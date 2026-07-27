class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        int[] op = new int[k];
        Map<Integer, Integer> freqmap = new HashMap<>();
        for (int num : nums) {
            freqmap.put(num, freqmap.getOrDefault(num, 0)+1);
        }
        List<Integer>[] bucket = new List[nums.length + 1];
        for (int num : freqmap.keySet()) {
            int freq = freqmap.get(num);
            if (bucket[freq] == null) {
                bucket[freq] = new ArrayList<>();
            }
            bucket[freq].add(num);
        }
        int count = 0;
        for (int i=bucket.length-1;i>=0 && count<k; i--) {
            if (bucket[i] != null) {
                for (int num: bucket[i]) {
                    if (count<k) {
                        op[count] = num;
                        count++;
                    } else {
                        break;
                    }
                }
            } 
        }
        return op;
    }
}
