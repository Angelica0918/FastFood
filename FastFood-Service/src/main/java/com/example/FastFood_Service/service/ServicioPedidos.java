package com.example.FastFood_Service.service;

import com.example.FastFood_Service.datastructures.Queue;
import com.example.FastFood_Service.datastructures.SinglyLinkedList;
import com.example.FastFood_Service.datastructures.Stack;
import com.example.FastFood_Service.dto.Historial;
import com.example.FastFood_Service.dto.Pedido;
import org.springframework.stereotype.Service;

@Service
public class ServicioPedidos {

    private SinglyLinkedList listaPedidos;
    private Queue colaPedidos;
    private Stack pilaHistorial;
    private int siguienteId;

    public ServicioPedidos() {
        this.listaPedidos = new SinglyLinkedList();
        this.colaPedidos = new Queue();
        this.pilaHistorial = new Stack();
        this.siguienteId = 1;
    }

    // cramos el paquetee
    public Pedido crearPedido(Pedido solicitud) {
        if (solicitud.getCliente() == null || solicitud.getCliente().isEmpty()) {
            throw new RuntimeException("El cliente es necesario");
        }
        if (solicitud.getDescripcion() == null || solicitud.getDescripcion().isEmpty()) {
            throw new RuntimeException("La descripción es necesaria");
        }
        if (solicitud.getPrecio() <= 0) {
            throw new RuntimeException("El precio debe ser mayor a cero");
        }

        Pedido nuevo = new Pedido(
                siguienteId++,
                solicitud.getCliente(),
                solicitud.getDescripcion(),
                solicitud.getPrecio(),
                "REGISTRADO"
        );

        listaPedidos.agregar(nuevo);
        colaPedidos.enqueue(nuevo);

        Historial historial = new Historial("CREAR", null, copiarPedido(nuevo));
        pilaHistorial.push(historial);

        return nuevo;
    }


    public Pedido[] verTodos() {
        return listaPedidos.obtenerTodos();
    }


    public Pedido buscarPorId(int id) {
        return listaPedidos.buscarPorId(id);
    }


    public Pedido cancelarPedido(int id) {
        Pedido pedido = listaPedidos.buscarPorId(id);
        if (pedido == null) {
            throw new RuntimeException("Pedido no encontrado");
        }

        Pedido antes = copiarPedido(pedido);
        pedido.setEstado("CANCELADO");
        colaPedidos.eliminarPorId(id);

        Pedido despues = copiarPedido(pedido);
        pilaHistorial.push(new Historial("CANCELAR", antes, despues));

        return pedido;
    }


    public Pedido despacharSiguiente() {
        if (colaPedidos.isEmpty()) {
            throw new RuntimeException("No hay pedidos para despachar");
        }

        Pedido pedido = colaPedidos.dequeue();
        if (pedido == null) {
            throw new RuntimeException("Error al sacar pedido");
        }

        Pedido antes = copiarPedido(pedido);
        pedido.setEstado("DESPACHADO");
        Pedido despues = copiarPedido(pedido);

        pilaHistorial.push(new Historial("DESPACHAR", antes, despues));

        return pedido;
    }


    public String[] verEstadisticas() {
        String[] estadisticas = new String[5];

        int total = listaPedidos.size();
        double totalPrecio = listaPedidos.calcularTotalRecursivo();
        int registrados = listaPedidos.contarPorEstado("REGISTRADO");
        int despachados = listaPedidos.contarPorEstado("DESPACHADO");
        int cancelados = listaPedidos.contarPorEstado("CANCELADO");

        estadisticas[0] = "Total pedidos: " + total;
        estadisticas[1] = "Total monto: " + totalPrecio;
        estadisticas[2] = "Registrados: " + registrados;
        estadisticas[3] = "Despachados: " + despachados;
        estadisticas[4] = "Cancelados: " + cancelados;

        return estadisticas;
    }


    public String verTotalRecursivo() {
        double total = listaPedidos.calcularTotalRecursivo();
        return "Total recursivo: " + total;
    }

    
    public String rollback() {
        if (pilaHistorial.isEmpty()) {
            throw new RuntimeException("No hay operaciones para deshacer");
        }

        Historial ultima = pilaHistorial.pop();
        String operacion = ultima.getOperacion();
        String mensaje = "";

        if (operacion.equals("CREAR")) {
            Pedido pedido = ultima.getDespues();
            listaPedidos.eliminarPorId(pedido.getId());
            colaPedidos.eliminarPorId(pedido.getId());
            mensaje = "Rollback: Se eliminó pedido " + pedido.getId();
        }
        else if (operacion.equals("CANCELAR")) {
            Pedido antes = ultima.getAntes();
            Pedido pedido = listaPedidos.buscarPorId(antes.getId());
            if (pedido != null) {
                pedido.setEstado(antes.getEstado());
                if (antes.getEstado().equals("REGISTRADO")) {
                    colaPedidos.enqueue(pedido);
                }
            }
            mensaje = "Rollback: Pedido " + antes.getId() + " ahora está " + antes.getEstado();
        }
        else if (operacion.equals("DESPACHAR")) {
            Pedido antes = ultima.getAntes();
            Pedido pedido = listaPedidos.buscarPorId(antes.getId());
            if (pedido != null) {
                pedido.setEstado(antes.getEstado());
                if (antes.getEstado().equals("REGISTRADO")) {
                    colaPedidos.enqueue(pedido);
                }
            }
            mensaje = "Rollback: Pedido " + antes.getId() + " ahora está " + antes.getEstado();
        }

        return mensaje;
    }

    private Pedido copiarPedido(Pedido pedido) {
        if (pedido == null) return null;
        return new Pedido(
                pedido.getId(),
                pedido.getCliente(),
                pedido.getDescripcion(),
                pedido.getPrecio(),
                pedido.getEstado()
        );
    }
}
