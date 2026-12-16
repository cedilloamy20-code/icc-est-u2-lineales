# Estructuras de datos lineales

**Proyecto:** `icc-est-u2-lineales`  
**Integrante:** Amy de los Ángeles Cedillo Herrera

**Nota:**

Ingeniero, disculpe. Por si acaso necesita revisar alguna otra cosa de mi actividad, le adjunto el enlace del repositorio:

https://github.com/cedilloamy20-code/icc-est-u2-lineales.git

Además, quería explicarle algunas cosas. Cuando estaba realizando los ejercicios para enviarle la actividad **“PC: Stacks 3 - Ejercicios”**, después de terminar solamente dos ejercicios, quise avanzar con más para poder entregarle algo de progreso. Sin embargo, ya tenía mucho sueño, así que puse una alarma y, al final, me quedé dormida. Por ese motivo, no alcancé a enviarle lo que ya había avanzado ni a realizar el commit, aunque sé perfectamente que usted había pedido, por favor, que hasta ese día se hiciera el commit del avance.

Le envié un correo para preguntarle si existía la posibilidad de que me ayudara a incluir ambos commits, el del avance y el del trabajo terminado, en la misma actividad.

Le pido disculpas por esta irresponsabilidad de mi parte y, por favor, quisiera pedirle que considere estos detalles. Dejo esta nota como constancia para que, si revisa mi actividad, pueda comprender por qué quizá no logré entregar a tiempo **“PC: Stacks 3 - Ejercicios”**.

En caso de que no sea posible ayudarme, lo entendería. De todas maneras, le agradezco mucho su tiempo y comprensión.



## Descripción

Proyecto de implementación de estructuras de datos lineales en Java.
Organiza ejemplos, demostraciones guiadas y ejercicios prácticos de
pilas (stacks).

## Organización del proyecto

```text
src/
├── App.java
├── modelo/
│   └── Persona.java
└── stacks/
    ├── StacksEjemplos.java
    ├── demos/
    │   ├── StacksDemos.java
    │   ├── StackDemo1.java
    │   ├── StackDemo2.java
    │   └── StackDemo3.java
    └── exercises/
        ├── StacksEjercicios.java
        ├── StackEjercicio1.java
        ├── StackEjercicio4.java
        ├── StackEjercicio6.java
        ├── StackEjercicio8.java
        ├── StackEjercicio9.java
        ├── StackEjercicio10.java
        └── StackEjercicio11.java
```

## Componentes

| Componente | Responsabilidad |
|---|---|
| `App.java` | Punto de entrada del proyecto. |
| `modelo/` | Modelos de datos compartidos. |
| `stacks/` | Implementaciones y aplicaciones de pilas. |
| `demos/` | Demostraciones guiadas del material teórico. |
| `exercises/` | Soluciones de ejercicios prácticos. |
| `*Ejemplos.java` | Ejemplos desarrollados en clase. |
| `*Demos.java` | Coordinación de las demostraciones. |
| `*Ejercicios.java` | Coordinación de los ejercicios. |

## Ejecución

`App.java` constituye el único punto de entrada del proyecto.

Las clases coordinadoras ejecutan los ejemplos, demostraciones
y ejercicios correspondientes a cada estructura de datos.

Cada demostración y ejercicio se implementa en un archivo
independiente, sin definir métodos `main` adicionales.

## Modelos compartidos

El paquete `modelo` contiene las clases reutilizables por las
diferentes estructuras de datos.

```java
public record Persona(int id, String name, int age) {}
```

## Material de referencia

- [Pilas en Java](https://pablot18.github.io/icc-mat-estructura_datos/03-data-structures/3.1.1-stacks/java/index.html)

