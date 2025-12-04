public class ItemMenu {
    
    private String id;
    private String nombre;
    private double precio;

    public ItemMenu (String id, String nombre, double precio){
        this.id = id;
        this.nombre = nombre;
        this.precio = precio;
    }
    public String getId () { 
        return id; 
    }
    public String getNombre (){ 
        return nombre; 
    }
    public double getPrecio () { 
        return precio; 
    }
    public void setPrecio (double precio){ 
        this.precio = precio;
    }
    public String obtenerDetalles(){
        return "Nombre: " + nombre + ", ID: " + id+ ", Precio: "+ precio ;
    }
    public double calcularSubtotal (){
        return precio;
    }

}

