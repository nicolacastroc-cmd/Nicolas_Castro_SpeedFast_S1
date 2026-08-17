public class Main {
    public static void main(String[] args) {
        System.out.println("SISTEMA DE REPARTO SPEEDFAST\n");

        Pedido pedido1 = new Comida("COM-101", "Av. Recoleta 1230");
        Pedido pedido2 = new Encomienda("ENC-202", "Calle Merino Jarpa 4500");
        Pedido pedido3 = new Express("EXP-303", "Providencia 890");

        System.out.println("[Pedido Comida]");
        System.out.println("N° Pedido: " + pedido1.getNumeropedido() + " | Destino: " + pedido1.getDireccion());
        pedido1.asignarRepartidor();
        pedido1.asignarRepartidor("Juan Pérez");
        System.out.println(); // Espacio en blanco

        System.out.println("[Pedido Encomienda]");
        System.out.println("N° Pedido: " + pedido2.getNumeropedido() + " | Destino: " + pedido1.getDireccion());
        pedido2.asignarRepartidor();
        pedido2.asignarRepartidor("Camila Soto");
        System.out.println();// Espacio en blanco


        System.out.println("[Pedido Express]");
        System.out.println("N° Pedido: " + pedido3.getNumeropedido() + " | Destino: " + pedido1.getDireccion());
        pedido3.asignarRepartidor();// Espacio en blanco
        pedido3.asignarRepartidor("Luis Díaz");
    }
}