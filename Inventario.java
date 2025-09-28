// Inventario.java
import java.util.ArrayList;
import java.util.List;

public class Inventario {
    private List<Item> items;

    public Inventario(List<Item> itemsIniciales) {
        if (itemsIniciales == null) this.items = new ArrayList<>();
        else this.items = new ArrayList<>(itemsIniciales);
    }

    public List<Item> getItems() {
        return new ArrayList<>(items);
    }

    public Item buscarItemPorId(int id) {
        for (Item it : items) {
            try {
                java.lang.reflect.Field f = it.getClass().getDeclaredField("id");
                f.setAccessible(true);
                int vid = f.getInt(it);
                if (vid == id) return it;
            } catch (Exception e) {
                // fallback: comparación por nombre no usada aquí
            }
        }
        return null;
    }

    public boolean usarItem(int id, Jugador usuario, List<Combatiente> objetivos, Batalla batalla) {
        Item it = buscarItemPorId(id);
        if (it == null) return false;
        if (it.getCantidad() <= 0) return false;
        it.aplicarItem(batalla, usuario, objetivos);
        return true;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        for (Item it : items) {
            sb.append(it.toString()).append("\n");
        }
        return sb.toString();
    }
}
