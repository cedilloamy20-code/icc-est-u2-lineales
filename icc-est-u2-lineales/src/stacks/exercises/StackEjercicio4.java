package stacks.exercises;

import java.util.Arrays;

public class StackEjercicio4 {

    static class PilaFija {
        private final int[] datos;
        private int tope;

        public PilaFija(int capacidad) {
            if (capacidad <= 0) {
                throw new IllegalArgumentException("La capacidad debe ser positiva");
            }
            this.datos = new int[capacidad];
            this.tope = 0;
        }

        public void push(int valor) {
            if (tope == datos.length) {
                throw new IllegalStateException("Pila llena");
            }
            datos[tope++] = valor;
        }

        public int pop() {
            if (isEmpty()) {
                throw new IllegalStateException("Pila vacía");
            }
            return datos[--tope];
        }

        public int peek() {
            if (isEmpty()) {
                throw new IllegalStateException("Pila vacía");
            }
            return datos[tope - 1];
        }

        public int size() {
            return tope;
        }

        public boolean isEmpty() {
            return tope == 0;
        }

        public int[] verEstado() {
            return Arrays.copyOf(datos, tope);
        }
    }

    public void run() {
        System.out.println("-- Ejercicio 3.04: Pila de capacidad fija --");

        // Caso 1: intentar meter un 3er elemento cuando la capacidad es 2
        PilaFija p1 = new PilaFija(2);
        p1.push(4);
        p1.push(5);
        String msg;
        try {
            p1.push(6);
            msg = "Insertado";
        } catch (IllegalStateException e) {
            msg = "Rechazar 6";
        }
        System.out.println("Caso 1 -> " + msg + "; " + Arrays.toString(p1.verEstado()));

        // Caso 2: capacidad 1, sacar y volver a meter
        PilaFija p2 = new PilaFija(1);
        p2.push(8);
        int val = p2.pop();
        p2.push(9);
        System.out.println("Caso 2 -> Retorno " + val + "; " + Arrays.toString(p2.verEstado()));

        // Prueba extra: hacer pop en pila vacía y luego insertar normal
        PilaFija p3 = new PilaFija(2);
        String errorVacia;
        try {
            p3.pop();
            errorVacia = "Extraído";
        } catch (IllegalStateException e) {
            errorVacia = "Rechazar pop vacío";
        }
        p3.push(15);
        System.out.println("Caso adicional -> " + errorVacia + "; tope=" + p3.peek()
                + ", size=" + p3.size());
        System.out.println();
    }
}