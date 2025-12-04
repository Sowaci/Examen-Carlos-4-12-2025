
import java.util.ArrayList;
public class GestorPedidos {

    private ArrayList <ItemMenu> items = new ArrayList<>();

    public GestorPedidos(){
        this.items = new ArrayList<>();
    }
    public void agregarItem (ItemMenu item){
        ItemMenu nuevoItemMenu = new ItemMenu(item.getId(), item.getNombre(), item.getPrecio());
        this.items.add(nuevoItemMenu);
        System.out.println(item.obtenerDetalles());
    }

    public double calcularTotal() {
        double total = 0;
        for (int i = 0; i < items.size(); i++) {
            ItemMenu item = items.get(i); 
            total += item.getPrecio(); 
        }
        return total;
    }
}
