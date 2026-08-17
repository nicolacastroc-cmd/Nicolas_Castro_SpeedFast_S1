public class Pedido {
    private String numeropedido;
    private String direccion;
    private String tipoPedido;


    // Constructor vacío


    public Pedido() {
    }

    // Constructores
    public Pedido(String numeropedido, String direccion, String tipoPedido) {
        this.numeropedido = numeropedido;
        this.direccion = direccion;
        this.tipoPedido = tipoPedido;

    }
 //Getter
    public String getNumeropedido() {
        return numeropedido;
    }

    public String getDireccion() {
        return direccion;
    }

    public String getTipoPedido() {
        return tipoPedido;

    }

    public void setNumeropedido(String numeropedido) {
        this.numeropedido = numeropedido;
    }

    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }

    public void setTipoPedido(String tipoPedido) {
        this.tipoPedido = tipoPedido;
    }

    // Sobrescribir
    public void asignarRepartidor() {
        System.out.println("Buscando un repartidor para el pedido " + numeropedido);
    }

    // Sobrecargar
    public void asignarRepartidor(String nombreRepartidor) {
        System.out.println("Asignando manualmente al repartidor " + nombreRepartidor + " para el pedido " + numeropedido);
    }
}
