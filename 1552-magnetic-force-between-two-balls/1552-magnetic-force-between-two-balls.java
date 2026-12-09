class Solution {
    public int maxDistance(int[] position, int m) {
       Arrays.sort(position);
        int low=1;
        int high=0;
        int ans=0;
        for(int c:position){
            high=Math.max(high,c);
        }
        while(low<=high){
            int mid=low+(high-low)/2;
            if(mag(position,mid,m)){
                ans=mid;
                low=mid+1;
            }else{
                high=mid-1;
            }
        }
            return ans;
        }

    
    public boolean mag(int[] position, int mid, int m){
        int count=1;
        int dis=position[0];
        for(int i=1;i<position.length;i++){
            if(position[i]-dis>=mid){
                count++;
                dis=position[i];
            }
            if (count >= m) return true;
        }   
        return false;
    }
}