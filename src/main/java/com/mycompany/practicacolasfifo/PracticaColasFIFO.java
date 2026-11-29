/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.practicacolasfifo;

/**
 *
 * @author angel
 */
public class PracticaColasFIFO {

    public static void main(String[] args) {
        Cola<String> cola = new Cola<>();

        System.out.println("PRUEBA DE ESTRUCTURA DE DATOS: COLA (FIFO)");
        System.out.println("¿Cola vacía al iniciar?: " + cola.isEmpty());
        cola.imprimirCola();

        // Inserción de elementos por el final (enqueue)
        System.out.println("\n 1. Encolando elementos (orden de llegada) ");
        String[] elementos = {"Documento_1.pdf", "Documento_2.pdf", "Documento_3.pdf", "Documento_4.pdf"};
        for (String doc : elementos) {
            System.out.println("enqueue(\"" + doc + "\")");
            cola.enqueue(doc);
        }
        cola.imprimirCola();

        // Consulta del frente sin eliminar (peek)
        System.out.println("\n 2. Consultando el frente (peek) ");
        System.out.println("Elemento al frente: " + cola.peek());
        System.out.println("Tamaño tras peek(): " + cola.size());

        // Extracción por el frente respetando FIFO (dequeue)
        System.out.println("\n 3. Desencolando elementos (orden de salida FIFO) ");
        while (!cola.isEmpty()) {
            System.out.println("dequeue() -> Salió: " + cola.dequeue());
            cola.imprimirCola();
        }

        // Validación de cola vacía
        System.out.println("\n 4. Verificación de excepción en cola vacía ");
        try {
            cola.dequeue();
        } catch (IllegalStateException e) {
            System.out.println("Excepción controlada: " + e.getMessage());
        }
    }
}
