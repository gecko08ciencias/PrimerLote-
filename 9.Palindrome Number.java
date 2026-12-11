//9.Palindrome Number
class Solution {
    public boolean isPalindrome(int x) {
        String cadena = String.valueOf((x));
        int i = 0;
        int j = cadena.length()-1;
        char primero = cadena.charAt(i);
        char ultimo = cadena.charAt(j);
       while (primero == ultimo){
        primero = cadena.charAt(i);
        ultimo = cadena.charAt(j);
        if(i == j){
            return true;
        }
         
        i++;
        j--;
        if(i == cadena.length()-1){
        return true;
       }
        
      
       }
        return false;
    }
   

    
}
