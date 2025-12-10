package com.example.FastFood_Service.datastructures;

import com.example.FastFood_Service.dto.Pedido;

public class Queue {

    private class Nodo {
        Pedido data;
        Nodo next;

        public Nodo(Pedido data) {
            this.data = data;
            this.next = null;
        }
    }

    private Nodo primero;
    private Nodo ultimo;

    public Queue() {
        this.primero = null;
        this.ultimo = null;
    }

    public void enqueue(Pedido pedido) {
        Nodo nuevo = new Nodo(pedido);

        if (ultimo == null) {
            primero = ultimo = nuevo;
            return;
        }

        ultimo.next = nuevo;
        ultimo = nuevo;
    }

    public Pedido dequeue() {
        if (primero == null) {
            return null;
        }

        Pedido data = primero.data;
        primero = primero.next;

        if (primero == null) {
            ultimo = null;
        }

        return data;
    }

    public boolean eliminarPorId(int id) {
        Nodo actual = primero;
        Nodo anterior = null;

        while (actual != null) {
            if (actual.data.getId() == id) {
                if (anterior == null) {
                    primero = actual.next;
                    if (primero == null) {
                        ultimo = null;
                    }
                } else {
                    anterior.next = actual.next;
                    if (anterior.next == null) {
                        ultimo = anterior;
                    }
                }
                return true;
            }
            anterior = actual;
            actual = actual.next;
        }
        return false;
    }

    public boolean isEmpty() {
        return primero == null;
    }

    public boolean contieneId(int id) {
        Nodo actual = primero;
        while (actual != null) {
            if (actual.data.getId() == id) {
                return true;
            }
            actual = actual.next;
        }
        return false;
    }
}
