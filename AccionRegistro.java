// AccionRegistro.java
public class AccionRegistro {
    private String texto;
    private int turnoNumero;
    private long timestamp;

    public AccionRegistro(String texto, int turnoNumero, long timestamp) {
        this.texto = texto;
        this.turnoNumero = turnoNumero;
        this.timestamp = timestamp;
    }

    public String getTexto() { return texto; }

    @Override
    public String toString() {
        return String.format("[%d] %s", turnoNumero, texto);
    }
}
