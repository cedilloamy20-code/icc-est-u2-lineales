package stacks.exercises;

import java.util.ArrayDeque;
import java.util.Deque;

public class StackEjercicio8 {

    public int diagnosticarDelimitadores(String texto) {
        Deque<Character> pila = new ArrayDeque<>();

        for (int i = 0; i < texto.length(); i++) {
            char c = texto.charAt(i);

            if (c == '(' || c == '[' || c == '{') {
                pila.push(c);
            } else if (c == ')' || c == ']' || c == '}') {
                // Si cierra sin haber abierto nada, falla aquí
                if (pila.isEmpty()) {
                    return i;
                }
                char abierto = pila.pop();
                if (!esPareja(abierto, c)) {
                    return i;
                }
            }
        }

        // Si sobraron símbolos sin cerrar, devuelve el largo del texto
        return pila.isEmpty() ? -1 : texto.length();
    }

    private boolean esPareja(char a, char b) {
        return (a == '(' && b == ')')
                || (a == '[' && b == ']')
                || (a == '{' && b == '}');
    }

    public void run() {
        System.out.println("-- Ejercicio 3.08: Diagnóstico de delimitadores --");

        String[] tests = {"([)]", "a)", "a(", "{[]}"};
        for (int i = 0; i < tests.length; i++) {
            System.out.println("Caso " + (i + 1) + " (\"" + tests[i] + "\") -> "
                    + diagnosticarDelimitadores(tests[i]));
        }

        // Prueba extra: código válido mezclado con letras y operadores
        String extra = "if (arr[i] == (x + y)) { return true; }";
        System.out.println("Caso adicional (\"" + extra + "\") -> "
                + diagnosticarDelimitadores(extra));
        System.out.println();
    }
}