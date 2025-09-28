// LoboJefe.java
public class LoboJefe extends Lobo {
    public LoboJefe(String nombre) {
        super(nombre, true);
    }

    @Override
    public AccionRegistro habilidadEspecial(Batalla batalla, Combatiente objetivo) {
        // Sobrescribe para efecto mayor: primer golpe crítico y reducción temporal de ataque enemigo (mecánicamente solo registro)
        int danio = (int) (getPoderAtaque() * 2.0);
        batalla.aplicarAtaque(this, objetivo);
        AccionRegistro ar = new AccionRegistro(getNombre() + " (Jefe) realiza un ataque devastador a " + objetivo.getNombre() + " causando " + danio + " de daño.", 0, System.currentTimeMillis());
        batalla.agregarRegistro(ar);
        return ar;
    }
}
