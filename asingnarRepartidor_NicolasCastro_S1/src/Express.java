public class Express extends Pedido{
    public Express(String numeropedido, String direccion) {
        super( numeropedido, direccion , "Compra Express (Supermercado/Farmacia)");
    }
    // Sobrescribir
    @Override
    public void asignarRepartidor() {
        System.out.println("Asignando repartidor para el pedido " + getNumeropedido() + " con destino a " + getDireccion() + "...");
        System.out.println("Repartidor más cercano con disponibilidad  encontrado.");
    }
    // Sobrecargar
    @Override
    public void asignarRepartidor(String nombreRepartidor) {
        System.out.println("Pedido " + getNumeropedido() + " asignado a " + nombreRepartidor);
    }

}
