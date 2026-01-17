package model;

public class PedidoComida extends Pedido{
    public PedidoComida(int idPedido, String direccionEntrega, double distanciaKm){
        super(idPedido, direccionEntrega, distanciaKm);
    }

    @Override
    public void calcularTiempoEntrega() {
        double tiempo = Math.round(15 + 2 * distanciaKm);
        int tiempoInt = (int) tiempo;
        System.out.println("Tiempo de Entrega: " + tiempoInt + " minutos");
    }

    @Override
    public void mostrarResumen(){
        super.mostrarResumen();
        System.out.println("Tipo de Pedido: Comida");
    }

}
