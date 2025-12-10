package com.example.FastFood_Service.dto;

public class Historial {
    private String operacion;
    private Pedido antes;
    private Pedido despues;

    public Historial() {}

    public Historial(String operacion, Pedido antes, Pedido despues) {
        this.operacion = operacion;
        this.antes = antes;
        this.despues = despues;
    }

    public String getOperacion() {
        return operacion;
    }
    public void setOperacion(String operacion) {
        this.operacion = operacion;
    }

    public Pedido getAntes() {
        return antes;
    }
    public void setAntes(Pedido antes) {
        this.antes = antes;
    }

    public Pedido getDespues() {
        return despues;
    }
    public void setDespues(Pedido despues) {
        this.despues = despues;
    }
}