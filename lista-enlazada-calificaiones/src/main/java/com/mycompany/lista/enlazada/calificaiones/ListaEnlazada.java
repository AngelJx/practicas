/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.lista.enlazada.calificaiones;

/**
 *
 * @author angel
 */
public class ListaEnlazada {
    private Nodo cabeza;
    private int tamanio;  

    public ListaEnlazada() {
        cabeza = null;
        tamanio = 0;
    }

    // Dice si la lista no tiene nada
    public boolean estaVacia() {
        return cabeza == null;
    }

    // Cuantas calificaciones hay
    public int getTamanio() {
        return tamanio;
    }

    // Mete un numero al principio
    public void insertarAlInicio(int dato) {
        Nodo nuevo = new Nodo(dato, cabeza); // el nuevo apunta a la que era la primera
        cabeza = nuevo;                      // y ahora el nuevo es el primero
        tamanio++;
    }

    // Mete un numero al final
    public void insertarAlfinal(int dato) {
        if (estaVacia()) {
            insertarAlInicio(dato);
            return;
        }
        Nodo aux = cabeza;
        while (aux.getSiguiente() != null) { 
            aux = aux.getSiguiente();
        }
        aux.setSiguiente(new Nodo(dato));
        tamanio++;
    }

    // Mete el numero en el lugar que le toca para que la lista
    // siempre quede ordenada de menor a mayor
    public void insertarOrdenado(int dato) {
        // Si esta vacia o el numero es el mas chico, va al principio
        if (estaVacia() || dato <= cabeza.getDato()) {
            insertarAlInicio(dato); 
            return;
        }

        Nodo nuevo = new Nodo(dato);
        Nodo aux = cabeza;

        // Avanza mientras el que sigue sea mas chico, asi nos quedamos justo antes de donde va el nuevo
        while (aux.getSiguiente() != null && aux.getSiguiente().getDato() < dato) {
            aux = aux.getSiguiente();
        }

        nuevo.setSiguiente(aux.getSiguiente()); // el nuevo se agarra del resto
        aux.setSiguiente(nuevo);                // y el de antes apunta al nuevo
        tamanio++;
    }

    // Quita el primero de la lista
    public void eliminarAlinicio() {
        if (estaVacia()) {
            return;
        }
        cabeza = cabeza.getSiguiente();
        tamanio--;
    }

    // Quita el primer Nodo que tenga ese numero
    public void eliminarPorValor(int valor) {
        if (estaVacia()) {
            return;
        }
        // Si el que buscamos es el primero
        if (cabeza.getDato() == valor) {
            eliminarAlinicio();
            return;
        }
        Nodo aux = cabeza;
        // Nos paramos una cajita antes de la que hay que quitar
        while (aux.getSiguiente() != null && aux.getSiguiente().getDato() != valor) {
            aux = aux.getSiguiente();
        }
        if (aux.getSiguiente() != null) {
            // "Brincamos" la cajita: el de antes se agarra del de despues
            aux.setSiguiente(aux.getSiguiente().getSiguiente());
            tamanio--;
        }
    }

    // Dice si el numero esta en la lista
    public boolean buscar(int valor) {
        Nodo aux = cabeza;
        while (aux != null) {          // revisamos TODAS, hasta la ultima
            if (aux.getDato() == valor) {
                return true;
            }
            aux = aux.getSiguiente();
        }
        return false;
    }

    // Regresa el Nodo de la posicion que se pida
    public Nodo obtenerNodo(int pos) {
        if (pos < 1 || pos > tamanio) {
            return null;  // esa posicion no existe
        }
        Nodo aux = cabeza;
        for (int i = 1; i < pos; i++) {
            aux = aux.getSiguiente();
        }
        return aux;
    }

    // Cambia el numero de una posicion
    public void actualizar(int pos, int dato) {
        Nodo n = obtenerNodo(pos);
        if (n != null) {
            n.setDato(dato);
        }
    }

    // Mete un numero en la posicion que se pida
    public void insertarEnPosiciion(int pos, int valor) {
        if (pos <= 1) {
            insertarAlInicio(valor);
            return;
        }
        if (pos > tamanio) {
            insertarAlfinal(valor);
            return;
        }
        Nodo anterior = obtenerNodo(pos - 1);
        anterior.setSiguiente(new Nodo(valor, anterior.getSiguiente()));
        tamanio++;
    }

    // Arma un texto con toda la lista, por ejemplo: [5, 7, 9]
    public String Tostring() {
        if (estaVacia()) {
            return "[ ] (todavia no hay calificaciones)";
        }
        String texto = "[";
        Nodo aux = cabeza;
        while (aux != null) {
            texto += aux.getDato();
            if (aux.getSiguiente() != null) {
                texto += ", ";
            }
            aux = aux.getSiguiente();
        }
        return texto + "]";
    }
}