class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        Map<Integer, Integer> count = new HashMap<>();
        for(int num : nums){
            count.put(num,count.getOrDefault(num,0)+1);
        }

        List<int[]> arr = new ArrayList<>();
        for(Map.Entry<Integer,Integer> e: count.entrySet()){
            arr.add(new int[]{e.getValue(),e.getKey()});
        }

        arr.sort((a,b)->Integer.compare(b[0],a[0]));

        int[] res = new int[k];

        for(int i=0;i<k;i++){
            res[i] = arr.get(i)[1];
        }
        return res;
    }
}
