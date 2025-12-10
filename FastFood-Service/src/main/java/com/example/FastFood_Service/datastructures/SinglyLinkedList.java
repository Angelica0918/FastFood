package com.example.FastFood_Service.datastructures;

import com.example.FastFood_Service.dto.Pedido;


    public class SinglyLinkedList {

        private class Nodo {
            Pedido data;
            Nodo next;

            public Nodo(Pedido pedido) {
                this.data = pedido;
                this.next = null;
            }
        }

        private Nodo head;
        private int size;

        public SinglyLinkedList() {
            this.head = null;
            this.size = 0;
        }

        public void agregar(Pedido pedido) {
            Nodo nuevo = new Nodo(pedido);
            if (head == null) {
                head = nuevo;
            } else {
                Nodo actual = head;
                while (actual.next != null) {
                    actual = actual.next;
                }
                actual.next = nuevo;
            }
            size++;
        }

        public Pedido buscarPorId(int id) {
            Nodo actual = head;
            while (actual != null) {
                if (actual.data.getId() == id) {
                    return actual.data;
                }
                actual = actual.next;
            }
            return null;
        }

        public boolean eliminarPorId(int id) {
            if (head == null) return false;

            if (head.data.getId() == id) {
                head = head.next;
                size--;
                return true;
            }

            Nodo actual = head;
            while (actual.next != null) {
                if (actual.next.data.getId() == id) {
                    actual.next = actual.next.next;
                    size--;
                    return true;
                }
                actual = actual.next;
            }
            return false;
        }

        public int size() {
            return size;
        }

        public Pedido[] obtenerTodos() {
            Pedido[] arreglo = new Pedido[size];
            Nodo actual = head;
            int i = 0;

            while (actual != null) {
                arreglo[i] = actual.data;
                actual = actual.next;
                i++;
            }

            return arreglo;
        }

        public double calcularTotalRecursivo() {
            return sumarRecursivo(head);
        }

        private double sumarRecursivo(Nodo nodo) {
            if (nodo == null) {
                return 0.0;
            }
            return nodo.data.getPrecio() + sumarRecursivo(nodo.next);
        }

        public int contarPorEstado(String estado) {
            int contador = 0;
            Nodo actual = head;

            while (actual != null) {
                if (estado.equals(actual.data.getEstado())) {
                    contador++;
                }
                actual = actual.next;
            }

            return contador;
        }
    }

