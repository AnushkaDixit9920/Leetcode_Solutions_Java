class Solution {
    public int minimumAverageDifference(int[] nums) {
        HashMap<Integer,Integer>mp= new HashMap<>();
        long prefsum=0;
        long suffsum=0;
        long totalsum=0;
        for(int j=0;j<nums.length;j++){
            totalsum+=nums[j];
        }
        for(int i=0;i<nums.length;i++){
            prefsum+=nums[i];
            suffsum=totalsum-prefsum;
            long n=i+1;
            long N=nums.length-i-1;
            if(N!=0){
                mp.put(i,(int)Math.abs((prefsum/n)-(suffsum/N)));
            }else if(N==0){
                mp.put(i,(int)Math.abs((prefsum/n)));
            }
            
        }
        int diff=Integer.MAX_VALUE;
        int index=0;
        for(var e:mp.entrySet()){
            if(e.getValue()<diff){
                diff=e.getValue();
                index=e.getKey();
            }else if(e.getValue()==diff){
                index=Math.min(index,e.getKey());
            }
        }
        return index;
    }
}