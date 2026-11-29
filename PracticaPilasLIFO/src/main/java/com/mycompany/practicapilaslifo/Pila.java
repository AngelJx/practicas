/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.practicapilaslifo;

/**
 *
 * @author angel
 */
public class Pila<T> {

    private Nodo<T> tope;
    private int tamano;

    // Construye una pila vacia inicializando el tope
    public Pila() {
        this.tope = null;
        this.tamano = 0;
    }

    // Agrega un nuevo elemento en el tope de la pila (operacion push)
    public void push(T valor) {
        Nodo<T> nuevo = new Nodo<>(valor);
        nuevo.setSiguiente(tope);
        tope = nuevo;
        tamano++;
    }

    // Retira y devuelve el elemento ubicado en el tope de la pila (operación pop)
    public T pop() {
        if (isEmpty()) {
            throw new IllegalStateException("La pila está vacía");
        }
        T valor = tope.getDato();
        tope = tope.getSiguiente();
        tamano--;
        return valor;
    }

    // Consulta el elemento que se encuentra en el tope sin retirarlo (operación peek)
    public T peek() {
        if (isEmpty()) {
            throw new IllegalStateException("La pila está vacía");
        }
        return tope.getDato();
    }

    // Indica si la pila no contiene elementos
    public boolean isEmpty() {
        return tope == null;
    }

    // Devuelve la cantidad actual de elementos almacenados en la pila
    public int size() {
        return tamano;
    }

    // Imprime en consola el estado actual de la pila desde el tope hasta la base
    public void imprimirPila() {
        if (isEmpty()) {
            System.out.println("Estado actual: [ Pila vacía ]");
            return;
        }
        Nodo<T> aux = tope;
        System.out.print("Tope -> ");
        while (aux != null) {
            System.out.print("[" + aux.getDato() + "]");
            if (aux.getSiguiente() != null) {
                System.out.print(" -> ");
            }
            aux = aux.getSiguiente();
        }
        System.out.println(" <- Base (Total: " + tamano + ")");
    }
}
