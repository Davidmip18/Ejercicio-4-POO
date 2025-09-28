// Jugador.java
import java.util.List;

public class Jugador extends Combatiente {
    private Rol rol;
    private Inventario inventario;

    public Jugador(String nombre, Rol rol, int vidaMaxima, int poderAtaque, Inventario inventario, boolean esJefe) {
        super(nombre, vidaMaxima, poderAtaque, esJefe);
        this.rol = rol;
        this.inventario = inventario;
    }

    public Rol getRol() { return rol; }
    public Inventario getInventario() { return inventario; }

    @Override
    public AccionRegistro tomarTurno(Batalla batalla, Jugador jugadorControladoPorUsuario) {
        // En este diseño, la interacción real (pedir opción por teclado) se hace en Principal.
        // Aquí retornamos null o una acción simbólica. Main invocará acciones concretas.
        return new AccionRegistro(getNombre() + " decide su acción (selección por UI)", 0, System.currentTimeMillis());
    }

    @Override
    public String desplegarMensajeInicio() {
        return getNombre() + " listo para la batalla como " + rol;
    }

    public String desplegarMensajeVictoria() {
        return getNombre() + " reclama la victoria!";
    }

    @Override
    public String toString() {
        return String.format("%s [%s] Vida:%d/%d", getNombre(), rol, getVidaActual(), getVidaMaxima());
    }
}
