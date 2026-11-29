/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.practicacolasfifo;

/**
 *
 * @author angel
 */

public class Cola<T> {

    private Nodo<T> frente;
    private Nodo<T> finalCola;
    private int tamano;
    
    // Construye una cola vacía inicializando sus referencias
    public Cola() {
        this.frente = null;
        this.finalCola = null;
        this.tamano = 0;
    }
    
    // Agrega un nuevo elemento al final de la cola
    public void enqueue(T valor) {
        Nodo<T> nuevo = new Nodo<>(valor);
        if (isEmpty()) {
            frente = nuevo;
        } else {
            finalCola.setSiguiente(nuevo);
        }
        finalCola = nuevo;
        tamano++;
    }
    
    // Retira y devuelve el elemento ubicado en el frente de la cola
    public T dequeue() {
        if (isEmpty()) {
            throw new IllegalStateException("La cola está vacía");
        }
        T valor = frente.getDato();
        frente = frente.getSiguiente();
        if (frente == null) {
            finalCola = null;
        }
        tamano--;
        return valor;
    }
    
    // Consulta el elemento que se encuentra al frente sin retirarlo
    public T peek() {
        if (isEmpty()) {
            throw new IllegalStateException("La cola está vacía");
        }
        return frente.getDato();
    }
    
    // Indica si la cola no contiene elementos
    public boolean isEmpty() {
        return frente == null;
    }
    
    // Devuelve el número de elementos almacenados actualmente en la cola
    public int size() {
        return tamano;
    }
    
    // Imprime en consola el contenido actual de la cola desde el frente hasta el final
    public void imprimirCola() {
        if (isEmpty()) {
            System.out.println("Estado actual: [ Cola vacía ]");
            return;
        }
        Nodo<T> aux = frente;
        System.out.print("Frente -> ");
        while (aux != null) {
            System.out.print("[" + aux.getDato() + "]");
            if (aux.getSiguiente() != null) {
                System.out.print(" -> ");
            }
            aux = aux.getSiguiente();
        }
        System.out.println(" <- Final (Total: " + tamano + ")");
    }
}
