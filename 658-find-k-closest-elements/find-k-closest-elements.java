class Solution {
    public class Doublet implements Comparable<Doublet>{
        int dist;
        int num;
        Doublet(int dist,int num){
            this.dist=dist;
            this.num=num;
        }
        public int compareTo(Doublet o){
          if (this.dist == o.dist) {
            return this.num - o.num; // Larger num gets popped first in reverseOrder
          }
            return this.dist - o.dist;
        }
    }
    public List<Integer> findClosestElements(int[] arr, int k, int x) {
        PriorityQueue<Doublet> pq=new PriorityQueue<>(Collections.reverseOrder());
        ArrayList<Integer> ans=new ArrayList<>();
        for(int i=0;i<arr.length;i++){
            int dist=Math.abs(arr[i]-x);
            Doublet d=new Doublet(dist,arr[i]);
            pq.add(d);
            if(pq.size()>k)pq.remove();
        }
         while (!pq.isEmpty()) {
            ans.add(pq.remove().num);
        }
        Collections.sort(ans);
        return ans;
    }
}