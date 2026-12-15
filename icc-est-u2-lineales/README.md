# Estructuras de datos lineales

**Proyecto:** `icc-est-u2-lineales`  
**Integrante:** Amy de los Ángeles Cedillo Herrera

## Descripción

Proyecto de implementación de estructuras de datos lineales en Java.
Organiza ejemplos y demostraciones guiadas de pilas (stacks).

## Organización del proyecto

```text
src/
├── App.java
├── modelo/
│   └── Persona.java
└── stacks/
    ├── StacksEjemplos.java
    └── demos/
        ├── StacksDemos.java
        ├── StackDemo1.java
        ├── StackDemo2.java
        └── StackDemo3.java
```

## Componentes

| Componente | Responsabilidad |
|---|---|
| `App.java` | Punto de entrada del proyecto. |
| `modelo/` | Modelos de datos compartidos. |
| `stacks/` | Implementaciones y aplicaciones de pilas. |
| `demos/` | Demostraciones guiadas del material teórico. |
| `StacksEjemplos.java` | Ejemplos desarrollados en clase. |
| `StacksDemos.java` | Coordinación de las demostraciones. |

## Ejecución

`App.java` constituye el único punto de entrada del proyecto.

Las clases coordinadoras ejecutan los ejemplos y demostraciones
correspondientes a cada estructura de datos.

Cada demostración se implementa en un archivo
independiente, sin definir métodos `main` adicionales.

## Modelos compartidos

El paquete `modelo` contiene las clases reutilizables por las
diferentes estructuras de datos.

```java
public record Persona(int id, String name, int age) {}
```

## Material de referencia

- [Pilas en Java](https://pablot18.github.io/icc-mat-estructura_datos/03-data-structures/3.1.1-stacks/java/index.html)