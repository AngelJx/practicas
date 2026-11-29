/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.practicapilaslifo;

/**
 *
 * @author angel
 */
public class PracticaPilasLIFO {

    public static void main(String[] args) {
        Pila<String> pilaHistorial = new Pila<>();

        System.out.println(" PILA (LIFO) ");
        System.out.println("Pila vacía al iniciar: " + pilaHistorial.isEmpty());
        pilaHistorial.imprimirPila();

        // 1. Insercion de elementos por el tope (push)
        System.out.println("\n 1. Apilando elementos (orden de entrada) ");
        String[] acciones = {
            "1. Abrir documento",
            "2. Escribir título",
            "3. Insertar tabla",
            "4. Cambiar fuente"
        };

        for (String accion : acciones) {
            System.out.println("push(\"" + accion + "\")");
            pilaHistorial.push(accion);
        }
        pilaHistorial.imprimirPila();

        // 2. Consulta del tope sin eliminar (peek)
        System.out.println("\n--- 2. Consultando el tope (peek) ---");
        System.out.println("Elemento en el tope: " + pilaHistorial.peek());
        System.out.println("Tamaño tras peek(): " + pilaHistorial.size());

        // 3. Extraccion por el tope respetando LIFO (pop)
        System.out.println("\n--- 3. Desapilando elementos (orden de salida LIFO) ---");
        while (!pilaHistorial.isEmpty()) {
            System.out.println("pop() -> Salió: " + pilaHistorial.pop());
            pilaHistorial.imprimirPila();
        }

        // 4. Validacion de excepcion en pila vacia
        System.out.println("\n--- 4. Verificacion de excepción en pila vacia ---");
        try {
            pilaHistorial.pop();
        } catch (IllegalStateException e) {
            System.out.println("Excepcion controlada: " + e.getMessage());
        }
    }
}
