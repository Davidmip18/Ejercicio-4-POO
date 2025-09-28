// Combatiente.java
public abstract class Combatiente {
    private String nombre;
    private int vidaActual;
    private int vidaMaxima;
    private int poderAtaque;
    private boolean estaVivo;
    private boolean esJefe;

    public Combatiente(String nombre, int vidaMaxima, int poderAtaque, boolean esJefe) {
        this.nombre = nombre;
        this.vidaMaxima = vidaMaxima;
        this.vidaActual = vidaMaxima;
        this.poderAtaque = poderAtaque;
        this.estaVivo = vidaMaxima > 0;
        this.esJefe = esJefe;
    }

    public String getNombre() { return nombre; }
    public int getVidaActual() { return vidaActual; }
    public int getVidaMaxima() { return vidaMaxima; }
    public int getPoderAtaque() { return poderAtaque; }
    public boolean isEstaVivo() { return estaVivo; }
    public boolean isJefe() { return esJefe; }

    public void recibirDanio(int danio) {
        if (!estaVivo) return;
        vidaActual -= Math.max(0, danio);
        if (vidaActual <= 0) {
            vidaActual = 0;
            estaVivo = false;
        }
    }

    public void curar(int cantidad) {
        if (!estaVivo) return;
        vidaActual += Math.max(0, cantidad);
        if (vidaActual > vidaMaxima) vidaActual = vidaMaxima;
    }

    public String desplegarMensajeInicio() {
        return nombre + " entra al combate.";
    }

    public String desplegarMensajeMuerte() {
        return nombre + " ha caído.";
    }

    public abstract AccionRegistro tomarTurno(Batalla batalla, Jugador jugadorControladoPorUsuario);

    @Override
    public String toString() {
        return String.format("%s [Vida: %d/%d, Ataque: %d]%s",
            nombre, vidaActual, vidaMaxima, poderAtaque, (esJefe ? " (Jefe)" : ""));
    }

    @Override
    public boolean equals(Object obj) {
        if (!(obj instanceof Combatiente)) return false;
        Combatiente otro = (Combatiente) obj;
        return this.nombre != null && this.nombre.equals(otro.nombre);
    }
}
