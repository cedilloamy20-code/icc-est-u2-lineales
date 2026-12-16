package stacks.exercises;

import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.Deque;

public class StackEjercicio11 {

    public int[] resolverColisiones(int[] objetos) {
        Deque<Integer> pila = new ArrayDeque<>();

        for (int obj : objetos) {
            boolean choco = false;

            // Solo chocan si el del tope va a la derecha (+) y el nuevo a la izquierda (-)
            while (!pila.isEmpty() && pila.peek() > 0 && obj < 0) {
                int tope = pila.peek();
                int izq = Math.abs(obj);

                if (tope < izq) {
                    pila.pop(); // gana el negativo, sigue revisando
                } else if (tope == izq) {
                    pila.pop(); // se destruyen los dos
                    choco = true;
                    break;
                } else {
                    choco = true; // gana el de la pila
                    break;
                }
            }

            if (!choco) {
                pila.push(obj);
            }
        }

        // Pasar de la pila al arreglo en su orden original
        int[] res = new int[pila.size()];
        for (int i = res.length - 1; i >= 0; i--) {
            res[i] = pila.pop();
        }
        return res;
    }

    public void run() {
        System.out.println("-- Ejercicio 3.11: Colisión de objetos --");

        int[][] tests = {
            {5, 10, -5},
            {8, -8},
            {10, 2, -5},
            {-2, 3}
        };

        for (int i = 0; i < tests.length; i++) {
            System.out.println("Caso " + (i + 1) + " " + Arrays.toString(tests[i])
                    + " -> " + Arrays.toString(resolverColisiones(tests[i])));
        }

        // Prueba extra: un negativo grande se lleva varios positivos seguidos
        int[] extra = {-4, 2, 3, 5, -10, 6};
        System.out.println("Caso adicional " + Arrays.toString(extra)
                + " -> " + Arrays.toString(resolverColisiones(extra)));
        System.out.println();
    }
}