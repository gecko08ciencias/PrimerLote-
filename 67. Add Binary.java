//67. Add Binary
class Solution {
    public String addBinary(String a, String b) {
        StringBuilder resultado = new StringBuilder();
        int acarreo = 0;
        int i = a.length() - 1;
        int j = b.length() - 1;

        while (i >= 0 || j >= 0 || acarreo == 1) {
            int suma = acarreo;

            if (i >= 0) {
                suma += a.charAt(i) - '0';
                i--;
            }
            if (j >= 0) {
                suma += b.charAt(j) - '0';
                j--;
            }

            resultado.append(suma % 2);
            acarreo = suma / 2;
        }

        return resultado.reverse().toString();
    }
}
