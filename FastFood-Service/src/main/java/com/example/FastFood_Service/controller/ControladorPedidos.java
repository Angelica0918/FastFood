package com.example.FastFood_Service.controller;

import com.example.FastFood_Service.dto.Pedido;
import com.example.FastFood_Service.service.ServicioPedidos;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;


@RestController
    @RequestMapping("/api/pedidos")
    public class ControladorPedidos {

        @Autowired
        private ServicioPedidos servicio;

        @PostMapping
        public Object crear(@RequestBody Pedido pedido) {
            try {
                return servicio.crearPedido(pedido);
            } catch (Exception e) {
                return "Error: " + e.getMessage();
            }
        }

        @GetMapping
        public Object todos() {
            Pedido[] pedidos = servicio.verTodos();
            if (pedidos.length == 0) {
                return "No hay pedidos";
            }
            return pedidos;
        }

        @GetMapping("/{id}")
        public Object buscar(@PathVariable int id) {
            Pedido pedido = servicio.buscarPorId(id);
            if (pedido == null) {
                return "Pedido no encontrado";
            }
            return pedido;
        }

        @DeleteMapping("/{id}")
        public Object cancelar(@PathVariable int id) {
            try {
                return servicio.cancelarPedido(id);
            } catch (Exception e) {
                return "Error: " + e.getMessage();
            }
        }

        @PostMapping("/despachar")
        public Object despachar() {
            try {
                return servicio.despacharSiguiente();
            } catch (Exception e) {
                return "Error: " + e.getMessage();
            }
        }

        @GetMapping("/estadisticas")
        public Object estadisticas() {
            return servicio.verEstadisticas();
        }

        @GetMapping("/total-recursivo")
        public Object total() {
            return servicio.verTotalRecursivo();
        }

        @PostMapping("/rollback")
        public Object rollback() {
            try {
                return servicio.rollback();
            } catch (Exception e) {
                return "Error: " + e.getMessage();
            }
        }
    }

