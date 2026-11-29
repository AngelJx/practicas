/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.practicalistadoble;

/**
 *
 * @author angel
 */
public class nodoD {

    private int dato;
    private nodoD anterior;
    private nodoD siguiente;

    // Construye un nodo doble con el dato especificado y sus enlaces
    public nodoD(int dato) {
        this.dato = dato;
        this.anterior = null;
        this.siguiente = null;
    }

    // Construye un nodo doble especificando su dato y sus nodos adyacentes
    public nodoD(int dato, nodoD anterior, nodoD siguiente) {
        this.dato = dato;
        this.anterior = anterior;
        this.siguiente = siguiente;
    }

    public int getDato() {
        return dato;
    }

    public void setDato(int dato) {
        this.dato = dato;
    }

    public nodoD getAnterior() {
        return anterior;
    }

    public void setAnterior(nodoD anterior) {
        this.anterior = anterior;
    }

    public nodoD getSiguiente() {
        return siguiente;
    }

    public void setSiguiente(nodoD siguiente) {
        this.siguiente = siguiente;
    }
}