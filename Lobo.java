// Lobo.java
public class Lobo extends Enemigo {
    private double factorEvasion; // probabilidad de esquiva

    public Lobo(String nombre, boolean esJefe) {
        super(nombre, "Lobo", esJefe ? 90 : 50, esJefe ? 18 : 10, esJefe ? 0.35 : 0.15, esJefe);
        this.factorEvasion = esJefe ? 0.25 : 0.10;
    }

    @Override
    public AccionRegistro habilidadEspecial(Batalla batalla, Combatiente objetivo) {
        // Habilidad: ataque rápido que ignora parte de la defensa (representado con mayor daño)
        int danio = (int) (getPoderAtaque() * (isJefe() ? 1.6 : 1.2));
        batalla.aplicarAtaque(this, objetivo); // aplicarAtaque usa getPoderAtaque (simplificación)
        AccionRegistro ar = new AccionRegistro(getNombre() + " usa mordisco veloz sobre " + objetivo.getNombre() + " causando " + danio + " de daño.", 0, System.currentTimeMillis());
        batalla.agregarRegistro(ar);
        return ar;
    }

    @Override
    public String desplegarMensajeInicio() {
        return getNombre() + " gruñe mostrando sus colmillos.";
    }

    @Override
    public String desplegarMensajeMuerte() {
        return getNombre() + " deja escapar un último aullido.";
    }
}
