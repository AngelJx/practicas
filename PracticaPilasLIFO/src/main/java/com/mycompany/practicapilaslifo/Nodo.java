/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.practicapilaslifo;

/**
 *
 * @author angel
 */
public class Nodo<T> {

    private T dato;
    private Nodo<T> siguiente;
    
    // Construye un nodo con el dato indicado y su enlace siguiente
    public Nodo(T dato) {
        this.dato = dato;
        this.siguiente = null;
    }

    // Devuelve el dato almacenado en el nodo
    public T getDato() {
        return dato;
    }
    
    // Actualiza el dato almacenado en el nodo
    public void setDato(T dato) {
        this.dato = dato;
    }

    // Devuelve la referencia al siguiente nodo
    public Nodo<T> getSiguiente() {
        return siguiente;
    }

    // Establece la referencia al siguiente nodo
    public void setSiguiente(Nodo<T> siguiente) {
        this.siguiente = siguiente;
    }
}
