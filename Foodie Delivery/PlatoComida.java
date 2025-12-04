public class PlatoComida extends ItemMenu{

    private boolean esVegetariano;

    public PlatoComida (String id, String nombre, double precio, boolean esVegetariano){
        super(id, nombre, precio);
        this.esVegetariano = esVegetariano;
    }
    public boolean getEsVegetariano (){ return esVegetariano; }

    @Override
    public String obtenerDetalles() {
        if (esVegetariano == true){
            return super.obtenerDetalles() + ", La comida es vegetariana.";
        } else {
            return super.obtenerDetalles() + ", La comida no es vegetariana.";
        }
    }
}

