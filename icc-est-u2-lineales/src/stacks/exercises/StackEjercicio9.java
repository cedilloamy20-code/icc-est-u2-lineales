package stacks.exercises;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.NoSuchElementException;

public class StackEjercicio9 {

    static class PilaMinimo {
        private final Deque<Integer> datos = new ArrayDeque<>();
        private final Deque<Integer> minimos = new ArrayDeque<>();

        public void push(int val) {
            datos.push(val);
            // Guardar también en minimos si es menor o igual al mínimo actual
            if (minimos.isEmpty() || val <= minimos.peek()) {
                minimos.push(val);
            }
        }

        public int pop() {
            if (datos.isEmpty()) {
                throw new NoSuchElementException("Pila vacía");
            }
            int sacado = datos.pop();
            if (sacado == minimos.peek()) {
                minimos.pop();
            }
            return sacado;
        }

        public int peek() {
            if (datos.isEmpty()) {
                throw new NoSuchElementException("Pila vacía");
            }
            return datos.peek();
        }

        public int min() {
            if (minimos.isEmpty()) {
                throw new NoSuchElementException("Pila vacía");
            }
            return minimos.peek();
        }
    }

    public void run() {
        System.out.println("-- Ejercicio 3.09: Pila con consulta del mínimo --");

        // Caso 1: mínimos repetidos (5, 2, 2)
        PilaMinimo p1 = new PilaMinimo();
        p1.push(5);
        p1.push(2);
        p1.push(2);
        int pop1 = p1.pop();
        System.out.println("Caso 1 -> pop = " + pop1 + "; min = " + p1.min());

        // Caso 2: sacar el mínimo actual (4, 1)
        PilaMinimo p2 = new PilaMinimo();
        p2.push(4);
        p2.push(1);
        int pop2 = p2.pop();
        System.out.println("Caso 2 -> pop = " + pop2 + "; min = " + p2.min());

        // Prueba extra: usar negativos y revisar tope y mínimo al ir sacando
        PilaMinimo p3 = new PilaMinimo();
        p3.push(3);
        p3.push(-4);
        p3.push(0);
        int minInicial = p3.min();
        p3.pop(); // saca el 0
        p3.pop(); // saca el -4
        System.out.println("Caso adicional -> min inicial = " + minInicial
                + "; tope actual = " + p3.peek() + ", min actual = " + p3.min());
        System.out.println();
    }
}