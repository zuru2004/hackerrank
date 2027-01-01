class Solution {
    public int totalFruit(int[] fruits) {
        Map<Integer,Integer> res=new HashMap<>();
        int low=0,diff=0;
        for(int high=0;high<fruits.length;high++){
            res.put(fruits[high],res.getOrDefault(fruits[high],0)+1);
            while(res.size()>2){
                if(res.get(fruits[low])>1)
                res.put(fruits[low],res.get(fruits[low]-1));
                else
                res.remove(fruits[low]);
                low++;
            }
            diff=Math.max(diff,high-low+1);
        }
        return diff;
    }
}