// Item.java
import java.util.List;

public class Item {
    private int id;
    private String nombre;
    private String descripcion;
    private int cantidad;
    private EfectoTipo efectoTipo;
    private int valorEfecto;
    private boolean afectacionMultiple;

    public Item(int id, String nombre, String descripcion, int cantidad, EfectoTipo efectoTipo, int valorEfecto, boolean afectacionMultiple) {
        this.id = id;
        this.nombre = nombre;
        this.descripcion = descripcion;
        this.cantidad = cantidad;
        this.efectoTipo = efectoTipo;
        this.valorEfecto = valorEfecto;
        this.afectacionMultiple = afectacionMultiple;
    }

    public String getNombre() { return nombre; }
    public int getCantidad() { return cantidad; }

    public void decrementarCantidad(int cantidadUsada) {
        cantidad -= cantidadUsada;
        if (cantidad < 0) cantidad = 0;
    }

    // Aplica el efecto del item sobre la lista de objetivos. Retorna registro textual
    public AccionRegistro aplicarItem(Batalla batalla, Jugador usuario, List<Combatiente> objetivos) {
        StringBuilder sb = new StringBuilder();
        sb.append(usuario.getNombre()).append(" usa ").append(nombre).append(". ");
        if (efectoTipo == EfectoTipo.CURAR) {
            for (Combatiente c : objetivos) {
                c.curar(valorEfecto);
                sb.append(String.format("%s recupera %d de vida. ", c.getNombre(), valorEfecto));
            }
        } else if (efectoTipo == EfectoTipo.BUFF_ATAQUE) {
            // Para simplicidad: aplicado como incremento temporal: aquí lo representamos como curación simbólica en registro.
            for (Combatiente c : objetivos) {
                sb.append(String.format("%s recibe +%d ataque por 1 turno. ", c.getNombre(), valorEfecto));
            }
        }
        decrementarCantidad(1);
        AccionRegistro ar = new AccionRegistro(sb.toString(), batallaHashCode(), System.currentTimeMillis());
        batalla.agregarRegistro(ar);
        return ar;
    }

    private int batallaHashCode() {
        // placeholder para número de turno en este prototipo
        return (int) (System.currentTimeMillis() % 10000);
    }

    @Override
    public String toString() {
        return String.format("%s (x%d): %s", nombre, cantidad, descripcion);
    }
}
