package model;

public class PedidoExpress extends Pedido{
    public PedidoExpress(int idPedido, String direccionEntrega, double distanciaKm){
        super(idPedido, direccionEntrega, distanciaKm);
    }

    @Override
    public void calcularTiempoEntrega() {
        double tiempo = Math.round ((distanciaKm > 5) ?  10 + 5 * distanciaKm : 10);
        int tiempoInt = (int) tiempo;
        System.out.println("Tiempo de Entrega: " + tiempoInt + " minutos");
    }

    @Override
    public void mostrarResumen(){
        super.mostrarResumen();
        System.out.println("Tipo de Pedido: Express");
    }
}
