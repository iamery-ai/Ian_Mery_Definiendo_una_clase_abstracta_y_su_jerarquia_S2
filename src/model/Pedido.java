package model;

public abstract class Pedido {
    int idPedido;
    String direccionEntrega;
    double distanciaKm;

    public Pedido(int idPedido, String direccionEntrega, double distanciaKm){
        this.idPedido = idPedido;
        this.direccionEntrega = direccionEntrega;
        this.distanciaKm = distanciaKm;
    }

    public void mostrarResumen(){
        System.out.println("ID Pedido: "+ idPedido);
        System.out.println("Direccion Entrega: "+ direccionEntrega);
        System.out.println("Distancia KM: " + distanciaKm);
    }

    public abstract void calcularTiempoEntrega();
}
