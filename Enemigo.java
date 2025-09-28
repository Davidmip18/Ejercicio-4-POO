// Enemigo.java
import java.util.List;
import java.util.Random;

public abstract class Enemigo extends Combatiente {
    private String tipoEnemigo;
    private double probabilidadAccionEspecial;
    private Random random = new Random();

    public Enemigo(String nombre, String tipoEnemigo, int vidaMaxima, int poderAtaque, double probabilidadAccionEspecial, boolean esJefe) {
        super(nombre, vidaMaxima, poderAtaque, esJefe);
        this.tipoEnemigo = tipoEnemigo;
        this.probabilidadAccionEspecial = probabilidadAccionEspecial;
    }

    public String getTipoEnemigo() { return tipoEnemigo; }
    public double getProbabilidadAccionEspecial() { return probabilidadAccionEspecial; }

    public abstract AccionRegistro habilidadEspecial(Batalla batalla, Combatiente objetivo);

    @Override
    public AccionRegistro tomarTurno(Batalla batalla, Jugador jugadorControladoPorUsuario) {
        // IA básica: decide usar habilidad especial con cierta probabilidad, sensible a estado
        List<Combatiente> posibles = batalla.getObjetivosPosibles(this);
        Combatiente objetivo = posibles.isEmpty() ? null : posibles.get(random.nextInt(posibles.size()));
        if (objetivo == null) {
            return new AccionRegistro(getNombre() + " no encuentra objetivo.", 0, System.currentTimeMillis());
        }
        double r = random.nextDouble();
        if (r <= probabilidadAccionEspecial) {
            return habilidadEspecial(batalla, objetivo);
        } else {
            // ataque simple
            int danio = this.getPoderAtaque();
            batalla.aplicarAtaque(this, objetivo);
            AccionRegistro ar = new AccionRegistro(getNombre() + " ataca a " + objetivo.getNombre() + " por " + danio + " de daño.", 0, System.currentTimeMillis());
            batalla.agregarRegistro(ar);
            return ar;
        }
    }

    @Override
    public String toString() {
        return String.format("%s (%s) Vida:%d/%d", getNombre(), tipoEnemigo, getVidaActual(), getVidaMaxima());
    }
}
