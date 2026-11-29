/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.practicalistadoble;

/**
 *
 * @author angel
 */
public class PracticaListaDoble {

    public static void main(String[] args) {
        listaDoble lista = new listaDoble();

        System.out.println("1. PRUEBA DE INSERCIONES BASE Y EN POSICION ");
        lista.insertarInicio(20);
        lista.insertarFinal(40);
        lista.insertarEnPosicion(0, 10);  // Al inicio -> [10, 20, 40]
        lista.insertarEnPosicion(2, 30);  // En medio  -> [10, 20, 30, 40]
        lista.insertarEnPosicion(4, 50);  // Al final  -> [10, 20, 30, 40, 50]

        lista.imprimirAdelante();
        lista.imprimirAtras();

        System.out.println("\n2. PRUEBA DE ELIMINAR POR VALOR ");
        System.out.println("Eliminar valor 30 (en medio): " + lista.eliminarPorValor(30));
        System.out.println("Eliminar valor 10 (cabeza):   " + lista.eliminarPorValor(10));
        System.out.println("Eliminar valor 99 (no existe):" + lista.eliminarPorValor(99));
        lista.imprimirAdelante();
        lista.imprimirAtras();

        System.out.println("\n3. PRUEBA DE ELIMINAR EN POSICION ");
        // Estado actual: [20, 40, 50]
        int eliminado = lista.eliminarEnPosicion(1); // Elimina 40
        System.out.println("Dato eliminado en posición 1: " + eliminado);
        lista.imprimirAdelante();
        lista.imprimirAtras();

        System.out.println("\n=== 4. PRUEBA DE ELIMINAR ÚLTIMO ===");
        System.out.println("eliminarUltimo() -> " + lista.eliminarUltimo()); // Elimina 50
        lista.imprimirAdelante();
        System.out.println("eliminarUltimo() (único elemento) -> " + lista.eliminarUltimo()); // Elimina 20
        lista.imprimirAdelante();
        System.out.println("eliminarUltimo() (lista vacía) -> " + lista.eliminarUltimo());

        System.out.println("\n5. VALIDACION DE ÍNDICES FUERA DE RANGO ===");
        try {
            lista.eliminarEnPosicion(0);
        } catch (IndexOutOfBoundsException e) {
            System.out.println("Excepcion controlada en eliminarEnPosicion: " + e.getMessage());
        }

        try {
            lista.insertarEnPosicion(5, 100);
        } catch (IndexOutOfBoundsException e) {
            System.out.println("Excepción controlada en insertarEnPosicion: " + e.getMessage());
        }

        System.out.println("\n6. PRUEBA DE INSERTAR ORDENADO ");
        listaDoble listaOrdenada = new listaDoble();
        int[] desordenados = {35, 10, 50, 25, 40, 5, 50};

        for (int num : desordenados) {
            System.out.println("insertarOrdenado(" + num + ")");
            listaOrdenada.insertarOrdenado(num);
        }

        System.out.println("\nResultado final ordenado (verificación en ambos sentidos):");
        listaOrdenada.imprimirAdelante();
        listaOrdenada.imprimirAtras();
    }
}
