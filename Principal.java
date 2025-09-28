// Principal.java
import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.util.Scanner;

public class Principal {
    private static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        System.out.println("=== Simulador: Juego de Batalla (POO - Prototipo) ===");
        boolean salir = false;
        while (!salir) {
            System.out.println("\nMenú principal:");
            System.out.println("1) Iniciar batalla");
            System.out.println("2) Salir");
            System.out.print("> ");
            String op = sc.nextLine();
            switch (op) {
                case "1":
                    iniciarBatalla();
                    break;
                case "2":
                    salir = true;
                    break;
                default:
                    System.out.println("Opción inválida.");
                    break;
            }
        }
        System.out.println("Gracias por usar el simulador.");
    }

    private static void iniciarBatalla() {
        System.out.println("Nombre del jugador:");
        String nombre = sc.nextLine().trim();
        System.out.println("Elija rol: 1) Guerrero  2) Explorador");
        String r = sc.nextLine().trim();
        Rol rol = r.equals("1") ? Rol.GUERRERO : Rol.EXPLORADOR;
        // Estadísticas base por rol
        Inventario inventario;
        if (rol == Rol.GUERRERO) {
            List<Item> items = new ArrayList<>();
            items.add(new Item(1, "Poción pequeña", "Recupera 20 HP", 2, EfectoTipo.CURAR, 20, false));
            inventario = new Inventario(items);
        } else {
            List<Item> items = new ArrayList<>();
            items.add(new Item(1, "Poción mediana", "Recupera 30 HP", 4, EfectoTipo.CURAR, 30, false));
            items.add(new Item(2, "Bomba de fuerza", "Aumenta ataque +5 por 1 turno", 2, EfectoTipo.BUFF_ATAQUE, 5, false));
            inventario = new Inventario(items);
        }
        Jugador jugador = new Jugador(nombre, rol, rol == Rol.GUERRERO ? 120 : 90, rol == Rol.GUERRERO ? 18 : 12, inventario, false);

        // Crear entre 1 y 3 enemigos aleatorios; al menos 2 tipos (Lobo y Esqueleto) y posibilidad de jefe
        Random rand = new Random();
        int cantidad = rand.nextInt(3) + 1; // 1..3
        List<Enemigo> enemigos = new ArrayList<>();
        for (int i = 0; i < cantidad; i++) {
            boolean isLobo = rand.nextBoolean();
            boolean esJefe = rand.nextDouble() < 0.25; // 25% de que sea jefe
            if (isLobo) {
                enemigos.add(esJefe ? new LoboJefe("LoboJefe#" + (i+1)) : new Lobo("Lobo#" + (i+1), false));
            } else {
                enemigos.add(esJefe ? new EsqueletoJefe("EsqueletoJefe#" + (i+1)) : new Esqueleto("Esqueleto#" + (i+1), false));
            }
        }

        Batalla batalla = new Batalla(jugador, enemigos);

        // Mensajes de inicio
        System.out.println("\n== Inicio de batalla ==");
        System.out.println(jugador.desplegarMensajeInicio());
        for (Enemigo e : enemigos) {
            System.out.println(e.desplegarMensajeInicio());
        }

        // Loop de turnos
        while (!batalla.estaFinalizada()) {
            mostrarEstado(batalla);
            Combatiente actual = batalla.obtenerCombatienteActual();
            if (actual == null) break;
            System.out.println("\nTurno de: " + actual.getNombre());
            if (actual instanceof Jugador) {
                // Menú del jugador
                System.out.println("Elige acción: 1) Atacar   2) Usar item   3) Pasar   4) Salir batalla");
                String elec = sc.nextLine().trim();
                if (elec.equals("1")) {
                    List<Combatiente> objetivos = batalla.getObjetivosPosibles(actual);
                    if (objetivos.isEmpty()) {
                        System.out.println("No hay objetivos.");
                    } else {
                        for (int i = 0; i < objetivos.size(); i++) {
                            System.out.printf("%d) %s\n", i+1, objetivos.get(i).toString());
                        }
                        System.out.print("Selecciona objetivo: ");
                        int idx = Integer.parseInt(sc.nextLine()) - 1;
                        Combatiente objetivo = objetivos.get(idx);
                        batalla.aplicarAtaque(actual, objetivo);
                    }
                } else if (elec.equals("2")) {
                    System.out.println("Inventario:");
                    System.out.println(jugador.getInventario().toString());
                    System.out.print("Ingrese id de item a usar (o 0 para cancelar): ");
                    int id = Integer.parseInt(sc.nextLine());
                    if (id != 0) {
                        List<Combatiente> objetivos = new ArrayList<>();
                        System.out.println("Objetivo: 1) Yo mismo  2) Todos enemigos (si aplica)");
                        String sel = sc.nextLine().trim();
                        if (sel.equals("1")) objetivos.add(jugador);
                        else objetivos.addAll(batalla.getObjetivosPosibles(jugador));
                        boolean usado = jugador.getInventario().usarItem(id, jugador, objetivos, batalla);
                        System.out.println(usado ? "Item usado." : "No se pudo usar el item.");
                    }
                } else if (elec.equals("3")) {
                    System.out.println("Pasas el turno.");
                } else if (elec.equals("4")) {
                    System.out.println("Huyes de la batalla.");
                    return;
                } else {
                    System.out.println("Opción inválida, se considera pasar.");
                }
            } else if (actual instanceof Enemigo) {
                Enemigo en = (Enemigo) actual;
                AccionRegistro registro = en.tomarTurno(batalla, jugador);
                // ya agregado dentro del método
            }
            // Mostrar últimas 3 acciones
            System.out.println("\n-- Últimas acciones --");
            for (AccionRegistro ar : batalla.obtenerUltimasAcciones()) {
                System.out.println(ar.toString());
            }
            // Avanzar turno en la batalla
            batalla.avanzarTurno();
        }

        // Resultado final
        if (jugador.isEstaVivo()) {
            System.out.println("\n¡Victoria! " + jugador.desplegarMensajeVictoria());
        } else {
            System.out.println("\nDerrota. El jugador ha sido vencido.");
        }
    }

    private static void mostrarEstado(Batalla batalla) {
        System.out.println("\n--- Estado actual ---");
        System.out.println(batalla.getJugador().toString());
        for (Enemigo e : batalla.getEnemigos()) {
            System.out.println(e.toString());
        }
    }
}
