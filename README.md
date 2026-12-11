# PrimerLote-
# Nombre: Jasso Jiménez Sergio Itan
# Numero de cuenta: 324316348
Primer lote de ejercicios
1. Two sum
El codigo usa dos for anidados para ir buscando un par de numeros que su suma den target y  usa un if para ver si ya encontro esa pareja y crea un arreglo parra guardar los indices donde se encuentran esos numeros. si no encuentra ninguno entonces regresa el arreglo vacio.

9.Palindrome Number
El código convierte el número a texto con String.valueOf para poder comparar sus caracteres, usa dos índices, uno al inicio y otro al final, y un while que se repite mientras los caracteres de los extremos sean iguales; dentro vuelve a leer los extremos y usa un if para ver si los índices se encontraron en el centro, en cuyo caso regresa true, y si el while termina porque los caracteres ya no coinciden regresa false.

13. Roman to Integer
El código usa un método con switch para dar el valor de cada letra romana, y en el método principal un for recorre la cadena sacando el valor actual y, con un if, revisa si existe una letra siguiente para sacar su valor; si el actual es menor que el siguiente suma la diferencia y avanza el índice con i++ para saltarse esa letra, y si no, solo suma el actual.

14 Longest Common Prefix
El código usa un método auxiliar con un for que compara dos cadenas posición por posición mientras no se salga de ninguna, va guardando las letras que coinciden en un StringBuilder y con un if detecta la primera diferencia para devolver lo acumulado; el método principal toma la primera cadena como prefijo y con un for lo va reduciendo llamando al auxiliar contra cada una de las demás.

20. Valid Parentheses
El código usa un StringBuilder como pila y un for para recorrer la cadena; con un if revisa si el carácter es de apertura y lo apila con append, y con otro if revisa si es de cierre, verifica que la pila no esté vacía y compara el cierre con el tope para desapilar con deleteCharAt o devolver false; al final regresa pila.length() == 0.
  
22. Merge Two Sorted Lists
El código crea un nodo inicial en 0 y una referencia cola, y con un while recorre mientras ambas listas tengan nodos; con un if compara los valores y enlaza el menor a cola.next, avanza esa lista y avanza cola; al salir del while enlaza al final la lista que haya sobrado y regresa inicio.next.

27 Remove Element
El código usa un for para recorrer el arreglo y un if para ver si el elemento actual es distinto del valor a eliminar; si lo es, lo copia a la posición que marca el contador k y avanza k, y al final regresa k.

66 Plus One
El código empieza por el último dígito con un if para ver si es menor que 9 y, si lo es, le suma 1 y regresa el arreglo; si es 9 lo pone en 0 y usa un while para avanzar hacia la izquierda mientras los dígitos sean 9, y si encuentra uno menor que 9 le suma 1 y regresa; si el while termina sin encontrar uno, crea un arreglo nuevo con un espacio más y pone un 1 al inicio.

67. Add Binary
El código usa un StringBuilder y una variable de acarreo, y con un while recorre ambas cadenas desde el final mientras queden dígitos o haya acarreo; con dos if va sumando los dígitos de cada cadena si existen, agrega el bit suma % 2 y actualiza el acarreo con suma / 2, y al final invierte el StringBuilder con reverse.
69. Sqrt(x)
El código usa una variable long y un while que avanza r++ mientras r*r <= x; cuando el while termina, r ya es el primer valor cuyo cuadrado supera a x, así que regresa (int)(r - 1).
