//13. Roman to Integer
class Solution {
    public int valor(char a) {
        switch (a) {
            case 'M': return 1000;
            case 'D': return 500;
            case 'C': return 100;
            case 'L': return 50;
            case 'X': return 10;
            case 'V': return 5;
            case 'I': return 1;
            default:  return 0;
        }
    }

    public int romanToInt(String s) {
        int numero = 0;
        for (int i = 0; i < s.length(); i++) {
            int actual = valor(s.charAt(i));
            int despues = 0;

            if (i + 1 < s.length()) {         
                despues = valor(s.charAt(i + 1));
            }                                  

            if (actual < despues) {
                numero += despues - actual;
                i++;                            
            } else {
                numero += actual;
            }
        }
        return numero;
    }
}
