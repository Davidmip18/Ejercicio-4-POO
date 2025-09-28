// Batalla.java
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Deque;
import java.util.List;
import java.util.Random;

public class Batalla {
    private Jugador jugador;
    private List<Enemigo> enemigos;
    private int turnoIndice;
    private List<Combatiente> ordenTurnos;
    private Deque<AccionRegistro> registroAcciones;
    private Random random;
    private int contadorTurno = 1;

    public Batalla(Jugador jugador, List<Enemigo> enemigos) {
        this.jugador = jugador;
        this.enemigos = new ArrayList<>(enemigos);
        this.random = new Random();
        this.registroAcciones = new ArrayDeque<>();
        inicializarOrdenTurnos();
    }

    private void inicializarOrdenTurnos() {
        ordenTurnos = new ArrayList<>();
        ordenTurnos.add(jugador);
        ordenTurnos.addAll(enemigos);
        Collections.shuffle(ordenTurnos);
        turnoIndice = 0;
    }

    public List<Combatiente> getCombatientesVivos() {
        List<Combatiente> vivos = new ArrayList<>();
        if (jugador.isEstaVivo()) vivos.add(jugador);
        for (Enemigo e : enemigos) if (e.isEstaVivo()) vivos.add(e);
        return vivos;
    }

    public boolean estaFinalizada() {
        if (!jugador.isEstaVivo()) return true;
        boolean todosMuertos = true;
        for (Enemigo e : enemigos) if (e.isEstaVivo()) { todosMuertos = false; break; }
        return todosMuertos;
    }

    public void avanzarTurno() {
        List<Combatiente> vivos = getCombatientesVivos();
        if (vivos.isEmpty()) return;
        // Encuentra siguiente índice válido en ordenTurnos
        int intentos = 0;
        do {
            turnoIndice = (turnoIndice + 1) % ordenTurnos.size();
            intentos++;
            if (intentos > ordenTurnos.size()*2) break;
        } while (!ordenTurnos.get(turnoIndice).isEstaVivo());
    }

    public Combatiente obtenerCombatienteActual() {
        if (ordenTurnos == null || ordenTurnos.isEmpty()) return null;
        Combatiente actual = ordenTurnos.get(turnoIndice);
        if (!actual.isEstaVivo()) {
            // buscar siguiente vivo
            List<Combatiente> vivos = getCombatientesVivos();
            if (vivos.isEmpty()) return null;
            actual = vivos.get(0);
        }
        return actual;
    }

    public void aplicarAtaque(Combatiente atacante, Combatiente objetivo) {
        if (!atacante.isEstaVivo() || !objetivo.isEstaVivo()) return;
        int danioBase = atacante.getPoderAtaque();
        // Simplificación: no evasion aplicada explícitamente
        objetivo.recibirDanio(danioBase);
        agregarRegistro(new AccionRegistro(atacante.getNombre() + " ataca a " + objetivo.getNombre() + " por " + danioBase + " de daño.", contadorTurno++, System.currentTimeMillis()));
        if (!objetivo.isEstaVivo()) {
            agregarRegistro(new AccionRegistro(objetivo.getNombre() + " ha sido derrotado.", contadorTurno++, System.currentTimeMillis()));
        }
    }

    public void aplicarEfectoVeneno(Combatiente objetivo) {
        // Implementación simplificada: daño por veneno por llamada manual
        if (!objetivo.isEstaVivo()) return;
        objetivo.recibirDanio(2);
        agregarRegistro(new AccionRegistro(objetivo.getNombre() + " recibe 2 de daño por veneno.", contadorTurno++, System.currentTimeMillis()));
    }

    public void agregarRegistro(AccionRegistro accionRegistro) {
        registroAcciones.addLast(accionRegistro);
        while (registroAcciones.size() > 3) registroAcciones.removeFirst();
    }

    public List<AccionRegistro> obtenerUltimasAcciones() {
        return new ArrayList<>(registroAcciones);
    }

    public List<Enemigo> getEnemigos() {
        return new ArrayList<>(enemigos);
    }

    public Jugador getJugador() {
        return jugador;
    }

    public List<Combatiente> getObjetivosPosibles(Combatiente solicitante) {
        List<Combatiente> lista = new ArrayList<>();
        if (solicitante instanceof Jugador) {
            for (Enemigo e : enemigos) if (e.isEstaVivo()) lista.add(e);
        } else {
            if (jugador.isEstaVivo()) lista.add(jugador);
        }
        return lista;
    }
}
