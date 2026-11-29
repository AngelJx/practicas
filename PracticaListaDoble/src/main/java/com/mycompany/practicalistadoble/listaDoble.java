/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.practicalistadoble;

/**
 *
 * @author angel
 */
public class listaDoble {

    private nodoD cabeza;
    private nodoD cola;
    private int tamanio;

    // Inicializa una lista doble vacía
    public listaDoble() {
        this.cabeza = null;
        this.cola = null;
        this.tamanio = 0;
    }

    // Verifica si la lista no contiene elementos
    public boolean estaVacia() {
        return cabeza == null;
    }

    // Devuelve la cantidad actual de nodos en la lista
    public int getTamanio() {
        return tamanio;
    }

    // Inserta un nuevo nodo al inicio de la lista
    public void insertarInicio(int dato) {
        nodoD nuevo = new nodoD(dato);
        if (estaVacia()) {
            cabeza = nuevo;
            cola = nuevo;
        } else {
            nuevo.setSiguiente(cabeza);
            cabeza.setAnterior(nuevo);
            cabeza = nuevo;
        }
        tamanio++;
    }

    // Inserta un nuevo nodo al final de la lista
    public void insertarFinal(int dato) {
        nodoD nuevo = new nodoD(dato);
        if (estaVacia()) {
            cabeza = nuevo;
            cola = nuevo;
        } else {
            cola.setSiguiente(nuevo);
            nuevo.setAnterior(cola);
            cola = nuevo;
        }
        tamanio++;
    }

    // Inserta un elemento en una posición específica (base 0) manteniendo los dobles enlaces
    public void insertarEnPosicion(int pos, int dato) {
        if (pos < 0 || pos > tamanio) {
            throw new IndexOutOfBoundsException("Posición fuera de rango: " + pos + " (tamaño actual: " + tamanio + ")");
        }

        if (pos == 0) {
            insertarInicio(dato);
            return;
        }

        if (pos == tamanio) {
            insertarFinal(dato);
            return;
        }

        // Inserción intermedia: avanzar hasta el nodo que actualmente ocupa 'pos'
        nodoD actual = cabeza;
        for (int i = 0; i < pos; i++) {
            actual = actual.getSiguiente();
        }

        nodoD previo = actual.getAnterior();
        nodoD nuevo = new nodoD(dato);

        nuevo.setAnterior(previo);
        nuevo.setSiguiente(actual);
        previo.setSiguiente(nuevo);
        actual.setAnterior(nuevo);
        tamanio++;
    }

    // Inserta un elemento manteniendo la lista ordenada de forma ascendente
    public void insertarOrdenado(int dato) {
        if (estaVacia() || dato <= cabeza.getDato()) {
            insertarInicio(dato);
            return;
        }

        if (dato >= cola.getDato()) {
            insertarFinal(dato);
            return;
        }

        // Buscar el primer nodo cuyo dato sea mayor o igual al nuevo valor
        nodoD actual = cabeza.getSiguiente();
        while (actual != null && actual.getDato() < dato) {
            actual = actual.getSiguiente();
        }

        nodoD previo = actual.getAnterior();
        nodoD nuevo = new nodoD(dato);

        nuevo.setAnterior(previo);
        nuevo.setSiguiente(actual);
        previo.setSiguiente(nuevo);
        actual.setAnterior(nuevo);
        tamanio++;
    }

    // Elimina el primer nodo de la lista.
    public boolean eliminarInicio() {
        if (estaVacia()) {
            return false;
        }

        if (cabeza == cola) {
            cabeza = null;
            cola = null;
        } else {
            cabeza = cabeza.getSiguiente();
            cabeza.setAnterior(null);
        }
        tamanio--;
        return true;
    }

    // Elimina el último nodo de la lista aprovechando el apuntador cola
    public boolean eliminarUltimo() {
        if (estaVacia()) {
            return false;
        }

        if (cabeza == cola) {
            cabeza = null;
            cola = null;
        } else {
            cola = cola.getAnterior();
            cola.setSiguiente(null);
        }
        tamanio--;
        return true;
    }

    // Busca y elimina la primera ocurrencia del valor x en la lista.
    public boolean eliminarPorValor(int x) {
        if (estaVacia()) {
            return false;
        }

        nodoD actual = cabeza;
        while (actual != null && actual.getDato() != x) {
            actual = actual.getSiguiente();
        }

        if (actual == null) {
            return false;
        }

        if (actual == cabeza && actual == cola) {
            cabeza = null;
            cola = null;
        } else if (actual == cabeza) {
            cabeza = cabeza.getSiguiente();
            cabeza.setAnterior(null);
        } else if (actual == cola) {
            cola = cola.getAnterior();
            cola.setSiguiente(null);
        } else {
            actual.getAnterior().setSiguiente(actual.getSiguiente());
            actual.getSiguiente().setAnterior(actual.getAnterior());
        }

        actual.setAnterior(null);
        actual.setSiguiente(null);
        tamanio--;
        return true;
    }

    // Elimina el nodo ubicado en la posición pos (base 0) y devuelve su valor
    public int eliminarEnPosicion(int pos) {
        if (estaVacia() || pos < 0 || pos >= tamanio) {
            throw new IndexOutOfBoundsException("Posición fuera de rango: " + pos + " (tamaño actual: " + tamanio + ")");
        }

        int datoEliminado;

        if (pos == 0) {
            datoEliminado = cabeza.getDato();
            eliminarInicio();
            return datoEliminado;
        }

        if (pos == tamanio - 1) {
            datoEliminado = cola.getDato();
            eliminarUltimo();
            return datoEliminado;
        }

        nodoD actual = cabeza;
        for (int i = 0; i < pos; i++) {
            actual = actual.getSiguiente();
        }

        datoEliminado = actual.getDato();
        actual.getAnterior().setSiguiente(actual.getSiguiente());
        actual.getSiguiente().setAnterior(actual.getAnterior());
        actual.setAnterior(null);
        actual.setSiguiente(null);
        tamanio--;
        return datoEliminado;
    }

    // Busca si un valor entero existe dentro de la lista
    public boolean buscar(int x) {
        nodoD actual = cabeza;
        while (actual != null) {
            if (actual.getDato() == x) {
                return true;
            }
            actual = actual.getSiguiente();
        }
        return false;
    }

    // Imprime los elementos de la lista desde cabeza hasta cola
    public void imprimirAdelante() {
        if (estaVacia()) {
            System.out.println("Adelante: [ Lista vacía ]");
            return;
        }
        nodoD actual = cabeza;
        System.out.print("Cabeza -> ");
        while (actual != null) {
            System.out.print("[" + actual.getDato() + "]");
            if (actual.getSiguiente() != null) {
                System.out.print(" <-> ");
            }
            actual = actual.getSiguiente();
        }
        System.out.println(" <- Cola (Tamaño: " + tamanio + ")");
    }

    // Imprime los elementos de la lista en sentido inverso, desde cola hasta cabeza
    public void imprimirAtras() {
        if (estaVacia()) {
            System.out.println("Atrás:    [ Lista vacía ]");
            return;
        }
        nodoD actual = cola;
        System.out.print("Cola   -> ");
        while (actual != null) {
            System.out.print("[" + actual.getDato() + "]");
            if (actual.getAnterior() != null) {
                System.out.print(" <-> ");
            }
            actual = actual.getAnterior();
        }
        System.out.println(" <- Cabeza (Tamaño: " + tamanio + ")");
    }
}
