class Solution {
    public int[] twoSum(int[] nums, int target) {
       HashMap<Integer,Integer> map=new HashMap<>();
       int i=0;
       for(int num:nums){
          int compl=target-num;
          if(map.containsKey(compl)){
            return new int[]{map.get(compl),i};
          }
          map.put(num,i);
          i++;
       }
       return new int[]{};
    }
}