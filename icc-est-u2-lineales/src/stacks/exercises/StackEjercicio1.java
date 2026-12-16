package stacks.exercises;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.List;

public class StackEjercicio1 {

    public List<String> procesarOperaciones(String[] operaciones) {
        Deque<Integer> pila = new ArrayDeque<>();
        List<String> res = new ArrayList<>();

        for (String op : operaciones) {
            String cmd = op.trim();

            if (cmd.startsWith("push ")) {
                int num = Integer.parseInt(cmd.substring(5).trim());
                pila.push(num);
            } else {
                switch (cmd) {
                    case "peek":
                        res.add(pila.isEmpty() ? "Pila vacía" : String.valueOf(pila.peek()));
                        break;
                    case "pop":
                        res.add(pila.isEmpty() ? "Pila vacía" : String.valueOf(pila.pop()));
                        break;
                    case "size":
                        res.add(String.valueOf(pila.size()));
                        break;
                }
            }
        }
        return res;
    }

    public void run() {
        System.out.println("-- Ejercicio 3.01: Registro de números --");

        String[] caso1 = {"push 4", "push 7", "peek", "pop", "size"};
        System.out.println("Caso 1 -> " + String.join(", ", procesarOperaciones(caso1)));

        String[] caso2 = {"pop", "peek"};
        System.out.println("Caso 2 -> " + String.join(", ", procesarOperaciones(caso2)));

        // Prueba extra: vaciar toda la pila y seguir haciendo pop
        String[] extra = {"push 10", "push 20", "pop", "pop", "pop", "size"};
        System.out.println("Caso adicional -> " + String.join(", ", procesarOperaciones(extra)));
        System.out.println();
    }
}