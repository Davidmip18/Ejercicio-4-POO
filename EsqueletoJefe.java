// EsqueletoJefe.java
public class EsqueletoJefe extends Esqueleto {
    public EsqueletoJefe(String nombre) {
        super(nombre, true);
    }

    @Override
    public AccionRegistro habilidadEspecial(Batalla batalla, Combatiente objetivo) {
        // Versión jefe: veneno potente más daño inmediato
        String texto = String.format("%s (Jefe) invoca una maldición oscura sobre %s.", getNombre(), objetivo.getNombre());
        AccionRegistro ar = new AccionRegistro(texto, 0, System.currentTimeMillis());
        batalla.agregarRegistro(ar);
        objetivo.recibirDanio(10);
        batalla.agregarRegistro(new AccionRegistro(getNombre() + " inflige daño oscuro inmediato a " + objetivo.getNombre(), 0, System.currentTimeMillis()));
        return ar;
    }
}
