class Solution {

    class Pairs{
        int num;
        int freq;

        Pairs(int num, int freq){
            this.num = num;
            this.freq = freq;

        }
    }

    public int[] topKFrequent(int[] nums, int k) {

        HashMap<Integer, Integer> hmap = new HashMap<>();

        PriorityQueue<Pairs> pq = new PriorityQueue<>((a, b) -> {
            if(a.freq != b.freq){
                return Integer.compare(a.freq, b.freq);
            }
            else{
                return Integer.compare(a.freq, b.freq);
            }
        });

        int i = 0;
        for(i = 0; i < nums.length; i++){
            hmap.put(nums[i], hmap.getOrDefault(nums[i], 0) + 1);

        }

        for(int key : hmap.keySet()){
            pq.add(new Pairs(key, hmap.get(key)));

            if(pq.size() > k){
                pq.poll();
            }
        }

        int arr[] = new int[k];
        
        for(i = 0; i < arr.length; i++){
            arr[i] = pq.poll().num;
        }

        return arr;

        
    }
}