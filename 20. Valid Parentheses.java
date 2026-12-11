//20. Valid Parentheses
class Solution {
    public boolean isValid(String s) {
        StringBuilder pila = new StringBuilder();

        for (int i = 0; i < s.length(); i++) {
            char actual = s.charAt(i);

            if (actual == '(' || actual == '[' || actual == '{') {
                pila.append(actual);
            } else if (actual == ')' || actual == ']' || actual == '}') {
                if (pila.length() == 0) {
                    return false;
                }

                char ultimoEnPila = pila.charAt(pila.length() - 1);
                if ((actual == ')' && ultimoEnPila == '(') ||
                    (actual == ']' && ultimoEnPila == '[') ||
                    (actual == '}' && ultimoEnPila == '{')) {
                    pila.deleteCharAt(pila.length() - 1);
                } else {
                    return false;
                }
            }
        }
        return pila.length() == 0;
    }
}
