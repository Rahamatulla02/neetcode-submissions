class Solution {
    public int findMaxLength(int[] nums) {
        int res=0;
        int zero=0;
        int one=0;
        HashMap<Integer,Integer> hs = new HashMap<>();
        for(int i=0;i<nums.length;i++){
            if(nums[i]==0){
                zero++;
            }
            else{
                one++;
            }
            if(zero-one==0){
                res=Math.max(res,i+1);
            }
            else{
                if(hs.containsKey(zero-one)){
                    res = Math.max(res,i-hs.get(zero-one));
                }
                else{
                    hs.put(zero-one,i);
                }
            }
        }
        return res;
    }
}
