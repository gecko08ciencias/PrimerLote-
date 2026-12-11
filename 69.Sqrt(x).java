//69. Sqrt(x)
class Solution {
    public int mySqrt(int x) {
        long r = 0;
        
        while(r*r<=x){
           
            
          
             r++;
        }
        return (int) (r-1);
    }
}
