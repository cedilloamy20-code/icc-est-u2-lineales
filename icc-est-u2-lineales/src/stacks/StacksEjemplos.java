package stacks;
import java.util.Stack;
import modelo.Persona;

public class StacksEjemplos {
    public StacksEjemplos(){
        System.out.println("-----EJEMPLOS DE PILAS-----");
        runEjemplo1();
        runEjemplo2();
        runEjemplo3();
        System.out.println(runEjemplo4());

    }

    private boolean runEjemplo4() {
        System.out.println("\nE4 -> Validador ");
        String c ="(()[]";
        // (a+b) -> TRUE
        // (a+b} -> FALSE
        // [a+b) -> FALSE
        //{(a) + (a+b)} -> TRUE
        //{(a) + (a+b)] -> FALSE
        //((([a] + {a+b})) -> TRUE

        Stack<Character> s = new Stack<>();

        for (char ch : c.toCharArray()) {
            if (ch == '(' || ch == '[' || ch == '{') {
                s.push(ch);
            } else if (ch == ')' || ch == ']' || ch == '}') {
                if (s.isEmpty()) {
                    return false;
                }
                char u = s.pop();
                if (!esMismoTipo(u, ch)) {
                    return false;
                }
            }
        }
        return s.isEmpty();
    }

    private boolean esMismoTipo(char u, char c) {
        return (u == '(' && c == ')') ||
               (u == '[' && c == ']') ||
               (u == '{' && c == '}');
    }
    
    private void runEjemplo3(){
        System.out.println("\nE3 -> Stack de objetos");
        Stack<Persona> stack = new Stack<>();

        stack.push(new Persona(1, "Juan", 20));
        stack.push(new Persona(2, "Maria", 22));
        stack.push(new Persona(3, "Ana", 24));
        stack.push(new Persona(4, "Pedro", 25));
        stack.push(new Persona(5, "Juan", 30));

        System.out.println("Pila:\t " + stack);
        //Elimina al ultimo Juan y lo guarda en la variable
        Persona p = stack.pop();
        //Elimina a pedro
        stack.pop();
        //Elimina a Ana pero la imprime
        System.out.println(stack.pop());
        //Muestra a María pero no la elimina
        Persona p2 = stack.peek();
        //Agrega al ultimo Juan
        stack.push(p);
        System.out.println("Tamanio\t" + stack.size());

    }

    private void runEjemplo2(){
        System.out.println("\nE2 -> Stack ");

        Stack<Integer> stack = new Stack<>();

        stack.push(10);
        stack.push(20);
        stack.push(30);
        stack.push(40);
        stack.push(50);

        System.out.println("Tamanio\t"+stack.size());
        System.out.println("Tope\t" + stack.peek());
        System.out.println("Tamanio\t" + stack.size());
        System.out.println("Tope\t"+stack.pop());
        System.out.println("Tamanio\t" + stack.size());
        System.out.println("Pila\t" + stack);
    }

    private void runEjemplo1(){
        System.out.println("\nE1 - Stack con arreglo");

        int[] stack = new int[5];
        int size = 0;

        stack[size++] = 10;
        stack[size++] = 20;
        stack[size++] = 30;

        //Peek
        System.out.println("Top: " + stack[size-1]);

        //Poop
        int value = stack[--size];

        System.out.println("Saque -> " + value);
        System.out.println("New Top -> " + stack[size-1]);
        System.out.println("Tamanio -> " + size);
        System.out.println("Tamanio -> " + stack.length);
    }


}
