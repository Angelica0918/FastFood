package com.example.FastFood_Service.dto;

public class Pedido {
    private int id;
    private String cliente;
    private String descripcion;
    private double precio;
    private String estado;

    public Pedido() {}

    public Pedido(int id, String cliente, String descripcion, double precio, String estado) {
        this.id = id;
        this.cliente = cliente;
        this.descripcion = descripcion;
        this.precio = precio;
        this.estado = estado;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getCliente() { return cliente; }
    public void setCliente(String cliente) { this.cliente = cliente; }

    public String getDescripcion() { return descripcion; }
    public void setDescripcion(String descripcion) { this.descripcion = descripcion; }

    public double getPrecio() { return precio; }
    public void setPrecio(double precio) { this.precio = precio; }

    public String getEstado() { return estado; }
    public void setEstado(String estado) { this.estado = estado; }
}