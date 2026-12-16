package stacks.exercises;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.List;

public class StackEjercicio10 {

    // Ordena dejando el menor en el tope. Y el Peor caso: O(n^2) si viene invertida
    public void ordenarPila(Deque<Integer> pila) {
        Deque<Integer> aux = new ArrayDeque<>();

        while (!pila.isEmpty()) {
            int temp = pila.pop();

            // Regresar a la original los que sean mayores a temp
            while (!aux.isEmpty() && aux.peek() > temp) {
                pila.push(aux.pop());
            }

            aux.push(temp);
        }

        // Pasar todo de vuelta para que el menor quede arriba
        while (!aux.isEmpty()) {
            pila.push(aux.pop());
        }
    }

    private Deque<Integer> armarPila(int... nums) {
        Deque<Integer> pila = new ArrayDeque<>();
        for (int n : nums) {
            pila.push(n);
        }
        return pila;
    }

    private String vaciarEnOrden(Deque<Integer> pila) {
        if (pila.isEmpty()) {
            return "Sin elementos";
        }
        List<String> res = new ArrayList<>();
        while (!pila.isEmpty()) {
            res.add(String.valueOf(pila.pop()));
        }
        return String.join(", ", res);
    }

    public void run() {
        System.out.println("-- Ejercicio 3.10: Ordenamiento mediante pilas --");

        Deque<Integer> p1 = armarPila(3, 1, 4, 2);
        ordenarPila(p1);
        System.out.println("Caso 1 -> " + vaciarEnOrden(p1));

        Deque<Integer> p2 = armarPila(2, -1, 2);
        ordenarPila(p2);
        System.out.println("Caso 2 -> " + vaciarEnOrden(p2));

        Deque<Integer> p3 = armarPila();
        ordenarPila(p3);
        System.out.println("Caso 3 -> " + vaciarEnOrden(p3));

        // Prueba extra: negativos y repetidos ordenados de menor a mayor desde la base
        Deque<Integer> p4 = armarPila(-5, 0, 5, 10, 0);
        ordenarPila(p4);
        System.out.println("Caso adicional -> " + vaciarEnOrden(p4));
        System.out.println();
    }
}