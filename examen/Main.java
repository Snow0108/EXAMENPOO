public class Main {
    public static void main(String[] args) {
        GestorPedidos gestor = new GestorPedidos(5);

    
        gestor.agregarItem(new PlatoComida("P01", "Pizza ", 20000, true));
        gestor.agregarItem(new PlatoComida("P02", "Carne", 35000, false));
        
        gestor.agregarItem(new Bebida("B01", "Limonada", 3000, 500));
        gestor.agregarItem(new Bebida("B02", "Cerveza", 6500, 330));
        gestor.agregarItem(new Bebida("B03", "Agua", 4000, 800));
        gestor.agregarItem(new Bebida("B04", "Gaseosa", 5500, 250));
        gestor.mostrarPedido();
    }
}

