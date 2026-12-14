/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.lista.enlazada.calificaiones;
import java.util.Scanner;

/**
 *
 * @author angel
 */
public class Calificaiones {

    public static void main(String[] args) {
        Scanner leer = new Scanner(System.in);
        ListaEnlazada lista = new ListaEnlazada();
        int opcion;

        do {
            System.out.println();
            System.out.println("===== CALIFICACIONES DEL EXAMEN =====");
            System.out.println("1. Recibir calificacion de un alumno");
            System.out.println("2. Ver la lista ordenada");
            System.out.println("3. Ver minima, maxima y mediana");
            System.out.println("4. Ver la calificacion de una posicion");
            System.out.println("5. Corregir una calificacion");
            System.out.println("6. Eliminar una calificacion invalida");
            System.out.println("7. Saber si alguien saco cierta calificacion");
            System.out.println("8. Ver cuantos alumnos ya entregaron");
            System.out.println("0. Salir");
            System.out.print("Elige una opcion: ");
            opcion = leer.nextInt();

            switch (opcion) {
                case 1: {
                    // Cada calificacion que llega se mete en su lugar,
                    // asi la lista nunca se desordena
                    System.out.print("Calificacion que llego: ");
                    int cal = leer.nextInt();
                    lista.insertarOrdenado(cal);
                    System.out.println("Guardada. Lista: " + lista.Tostring());
                    break;
                }
                case 2: {
                    System.out.println("Lista: " + lista.Tostring());
                    break;
                }
                case 3: {
                    if (lista.estaVacia()) {
                        System.out.println("Todavia no hay calificaciones.");
                        break;
                    }
                    int n = lista.getTamanio();
                    // Como esta ordenada: la primera es la mas baja y la ultima la mas alta
                    int minima = lista.obtenerNodo(1).getDato();
                    int maxima = lista.obtenerNodo(n).getDato();

                    // La mediana es la de en medio.
                    // Si son pares no hay una sola de en medio, asi que
                    // sacamos el promedio de las dos de en medio
                    int medio = (n + 1) / 2;
                    double mediana;
                    if (n % 2 == 1) {
                        mediana = lista.obtenerNodo(medio).getDato();
                    } else {
                        mediana = (lista.obtenerNodo(medio).getDato()
                                + lista.obtenerNodo(medio + 1).getDato()) / 2.0;
                    }
                    System.out.println("Minima:  " + minima);
                    System.out.println("Maxima:  " + maxima);
                    System.out.println("Mediana: " + mediana);
                    break;
                }
                case 4: {
                    System.out.print("Posicion (1 a " + lista.getTamanio() + "): ");
                    int pos = leer.nextInt();
                    Nodo n = lista.obtenerNodo(pos);
                    if (n == null) {
                        System.out.println("Esa posicion no existe.");
                    } else {
                        System.out.println("En la posicion " + pos + " esta: " + n.getDato());
                    }
                    break;
                }
                case 5: {
                    // Para corregir quitamos la vieja y metemos la nueva con
                    // insertarOrdenado, asi la nueva cae en su lugar correcto
                    System.out.print("Calificacion equivocada: ");
                    int vieja = leer.nextInt();
                    if (!lista.buscar(vieja)) {
                        System.out.println("Esa calificacion no esta en la lista.");
                        break;
                    }
                    System.out.print("Calificacion correcta: ");
                    int nueva = leer.nextInt();
                    lista.eliminarPorValor(vieja);
                    lista.insertarOrdenado(nueva);
                    System.out.println("Corregida. Lista: " + lista.Tostring());
                    break;
                }
                case 6: {
                    System.out.print("Calificacion a eliminar: ");
                    int cal = leer.nextInt();
                    if (lista.buscar(cal)) {
                        lista.eliminarPorValor(cal);
                        System.out.println("Eliminada. Lista: " + lista.Tostring());
                    } else {
                        System.out.println("Esa calificacion no esta en la lista.");
                    }
                    break;
                }
                case 7: {
                    System.out.print("Calificacion a buscar: ");
                    int cal = leer.nextInt();
                    if (lista.buscar(cal)) {
                        System.out.println("Si, alguien saco " + cal + ".");
                    } else {
                        System.out.println("Nadie saco " + cal + ".");
                    }
                    break;
                }
                case 8: {
                    System.out.println("Alumnos que ya entregaron: " + lista.getTamanio());
                    break;
                }
                case 0: {
                    System.out.println("Adios.");
                    break;
                }
                default: {
                    System.out.println("Opcion no valida.");
                }
            }
        } while (opcion != 0);
    }
}