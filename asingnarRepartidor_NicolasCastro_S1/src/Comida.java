public class Comida extends Pedido {

    public Comida(String numeropedido,String direccion) {
        super(numeropedido,direccion,"comida (Restaurante)");
    }
    // Sobrescribir

    @Override
    public void asignarRepartidor() {
        System.out.println("Asignando repartidor para el pedido " + getNumeropedido() + " con destino a " + getDireccion() + "");
        System.out.println("Verificando mochila térmica... OK");
    }
    // Sobrecargar
    @Override
    public void asignarRepartidor(String nombreRepartidor) {
        System.out.println("Pedido " + getNumeropedido() + " asignado a " + nombreRepartidor);
    }


}
