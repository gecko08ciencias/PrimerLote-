//14. Longest Common Prefix
class Solution {
    public String repetidas(String a, String b){

        StringBuilder comun = new StringBuilder();

        for(int j = 0; j < a.length() && j < b.length(); j++){
            char letraA = a.charAt(j);
            char letraB = b.charAt(j);

            if(letraA != letraB){
                
             return comun.toString();
            } else{ comun.append(letraB);
            }

        }
        return comun.toString();
    }
     
    public String longestCommonPrefix(String[] strs) {
     
     String prefijo = strs[0];
     for(int i = 1; i < strs.length; i++){
        prefijo = repetidas(prefijo, strs[i]);
        
       
     }
     return prefijo;
    }
}
