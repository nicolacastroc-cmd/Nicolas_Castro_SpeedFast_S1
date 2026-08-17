public class Encomienda extends Pedido {

    public Encomienda(String numeropedido,String direccion){
        super(numeropedido,direccion, "Encomienda (Paquete/Documento)");
    }
    // Sobrescribir
    @Override
    public void asignarRepartidor() {
        System.out.println("Asignando repartidor para el pedido " + getNumeropedido() + " con destino a " + getDireccion() + "...");
        System.out.println("Validando peso y embalaje.. OK");
    }
    // Sobrecargar
    @Override
    public void asignarRepartidor(String nombreRepartidor) {
        System.out.println("Pedido " + getNumeropedido() + " asignado a " + nombreRepartidor);
    }


}


