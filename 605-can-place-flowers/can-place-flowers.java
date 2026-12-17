class Solution {
    public boolean canPlaceFlowers(int[] flowerbed, int n) {
        int count=0;
        for(int i=0;i<flowerbed.length;i++) {
           //checking position is empty 
            if(flowerbed[i]==0){
                // Check left and right positions
                if((i==0||flowerbed[i-1]==0) && (i==flowerbed.length-1||flowerbed[i+1]==0)){
                    // Plant flower
                    flowerbed[i] = 1;
                    count++;
                }
            }
        }
        return count >= n;
    }
}