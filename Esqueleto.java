// Esqueleto.java
public class Esqueleto extends Enemigo {
    private int duracionVeneno;

    public Esqueleto(String nombre, boolean esJefe) {
        super(nombre, "Esqueleto", esJefe ? 80 : 40, esJefe ? 16 : 8, esJefe ? 0.30 : 0.12, esJefe);
        this.duracionVeneno = esJefe ? 3 : 2;
    }

    @Override
    public AccionRegistro habilidadEspecial(Batalla batalla, Combatiente objetivo) {
        // Habilidad: aplica veneno que hará daño por turno (gestión interna de Batalla)
        String texto = String.format("%s lanza una maldición sobre %s: envenenado por %d turnos.",
            getNombre(), objetivo.getNombre(), duracionVeneno);
        AccionRegistro ar = new AccionRegistro(texto, 0, System.currentTimeMillis());
        batalla.agregarRegistro(ar);
        // Para este prototipo, aplicamos daño inmediato y añadimos efecto para futuro mediante Batalla.aplicarEfectoVeneno()
        objetivo.recibirDanio(3 * (isJefe() ? 2 : 1));
        batalla.agregarRegistro(new AccionRegistro(getNombre() + " causa daño por veneno inmediato a " + objetivo.getNombre(), 0, System.currentTimeMillis()));
        // En un diseño completo Batalla debe registrar efectos por turnos; aquí queda como simplificación.
        return ar;
    }

    @Override
    public String desplegarMensajeInicio() {
        return getNombre() + " surge de entre las sombras, huesos crujientes.";
    }

    @Override
    public String desplegarMensajeMuerte() {
        return getNombre() + " se deshace en polvo.";
    }
}
