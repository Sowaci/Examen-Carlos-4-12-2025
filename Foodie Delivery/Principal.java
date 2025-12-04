

public class Principal {
public static void main(String[] args) {
    
    GestorPedidos gestorPedidos = new GestorPedidos();
    ItemMenu pc1 = new PlatoComida("001", "Chuleta de cerdo", 30, false);
    ItemMenu pc2 = new PlatoComida("010", "Ensalada", 25, true);
    ItemMenu b1 = new Bebida("100", "Cerveza Poker", 5, 250);
    ItemMenu b2 = new Bebida("200", "Limonada de coco", 12, 200);

    gestorPedidos.agregarItem(pc1);
    gestorPedidos.agregarItem(pc2);
    gestorPedidos.agregarItem(b1);
    gestorPedidos.agregarItem(b2);

    System.out.println("El precio total es: " + gestorPedidos.calcularTotal());
}
}
