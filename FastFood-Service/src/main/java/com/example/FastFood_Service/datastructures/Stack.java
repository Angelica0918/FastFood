package com.example.FastFood_Service.datastructures;

import com.example.FastFood_Service.dto.Historial;

public class Stack {

    private class Nodo {
        Historial data;
        Nodo next;

        public Nodo(Historial data) {
            this.data = data;
            this.next = null;
        }
    }

    private Nodo top;
    private int size;

    public Stack() {
        this.top = null;
        this.size = 0;
    }

    public void push(Historial valor) {
        Nodo nuevo = new Nodo(valor);
        nuevo.next = top;
        top = nuevo;
        size++;
    }

    public Historial pop() {
        if (isEmpty()) {
            return null;
        }
        Historial valor = top.data;
        top = top.next;
        size--;
        return valor;
    }

    public Historial peek() {
        if (isEmpty()) {
            return null;
        }
        return top.data;
    }

    public boolean isEmpty() {
        return top == null;
    }

    public int size() {
        return size;
    }
}