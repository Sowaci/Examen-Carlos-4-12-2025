public class Bebida extends ItemMenu{
    
    private int volumenML;

    public Bebida (String id, String nombre, double precio, int volumenML){
        super(id, nombre, precio);
        this.volumenML = volumenML;
    }

    public int getVolumenML () { return volumenML; }

    @Override
    public String obtenerDetalles() {
        return super.obtenerDetalles() + ", Bebida de " + volumenML + "ML.";
    }
}
