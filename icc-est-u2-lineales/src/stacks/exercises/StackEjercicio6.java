package stacks.exercises;

import java.util.ArrayDeque;
import java.util.Deque;

public class StackEjercicio6 {

    public Deque<Integer> copiarPila(Deque<Integer> original) {
        Deque<Integer> aux = new ArrayDeque<>();
        Deque<Integer> copia = new ArrayDeque<>();

        // Pasar todo a la pila auxiliar (queda al revés)
        while (!original.isEmpty()) {
            aux.push(original.pop());
        }

        // Devolver a la original y llenar la copia al mismo tiempo
        while (!aux.isEmpty()) {
            int dato = aux.pop();
            original.push(dato);
            copia.push(dato);
        }

        return copia;
    }

    private Deque<Integer> armarPila(int... nums) {
        Deque<Integer> pila = new ArrayDeque<>();
        for (int n : nums) {
            pila.push(n);
        }
        return pila;
    }

    private String mostrarPila(Deque<Integer> pila) {
        Deque<Integer> aux = new ArrayDeque<>();
        while (!pila.isEmpty()) {
            aux.push(pila.pop());
        }
        StringBuilder sb = new StringBuilder("[");
        while (!aux.isEmpty()) {
            int val = aux.pop();
            pila.push(val);
            sb.append(val);
            if (!aux.isEmpty()) {
                sb.append(", ");
            }
        }
        sb.append("]");
        return sb.toString();
    }

    public void run() {
        System.out.println("-- Ejercicio 3.06: Copia independiente de una pila --");

        // Caso 1: [1, 2, 3]
        Deque<Integer> p1 = armarPila(1, 2, 3);
        Deque<Integer> c1 = copiarPila(p1);
        System.out.println("Caso 1 -> Original: " + mostrarPila(p1) + " | Copia: " + mostrarPila(c1));

        // Caso 2: pila vacía
        Deque<Integer> p2 = armarPila();
        Deque<Integer> c2 = copiarPila(p2);
        System.out.println("Caso 2 -> Original: " + mostrarPila(p2) + " | Copia: " + mostrarPila(c2));

        // Caso 3: [5, 5]
        Deque<Integer> p3 = armarPila(5, 5);
        Deque<Integer> c3 = copiarPila(p3);
        System.out.println("Caso 3 -> Original: " + mostrarPila(p3) + " | Copia: " + mostrarPila(c3));

        // Prueba extra: cambiar la copia para ver que la original no se altera
        Deque<Integer> p4 = armarPila(10, 20, 30);
        Deque<Integer> c4 = copiarPila(p4);
        c4.pop();
        c4.push(99);
        System.out.println("Caso adicional (independencia) -> Original: " + mostrarPila(p4)
                + " | Copia modificada: " + mostrarPila(c4));
        System.out.println();
    }
}