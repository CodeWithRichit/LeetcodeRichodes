class Solution {
    public class Pair implements Comparable<Pair>{
        int num;int freq;
        Pair(int freq,int num){
            this.freq=freq;
            this.num=num;
        }
        public int compareTo(Pair o){
            if(this.freq==o.freq)return this.num-o.num;
            return this.freq-o.freq;
        }
    }
    public int[] topKFrequent(int[] nums, int k) {
        PriorityQueue<Pair> pq=new PriorityQueue<>();
        HashMap<Integer,Integer> map=new HashMap<>();
        for(int i=0;i<nums.length;i++){
            if(!map.containsKey(nums[i])){
               map.put(nums[i],1);
            }
            else{
               int f=map.get(nums[i]);
               map.put(nums[i],f+1);
            }
        }
        for(Integer e:map.keySet()){
            Pair p=new Pair(map.get(e),e);
            pq.add(p);
            if(pq.size()>k)pq.remove();
        }
        int[] ans=new int[k];
        for(int i=0;i<k;i++){
           Pair p=pq.remove();
           ans[i]=p.num;
        }
        return ans;
    }
}