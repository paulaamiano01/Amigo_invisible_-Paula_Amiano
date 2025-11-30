import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        iniciarJuego(scanner);
        scanner.close();
    }

    private static void iniciarJuego(Scanner scanner) {
        int numAmigos = obtenerNumeroAmigos(scanner);

        List<String> nombresAmigos = new ArrayList<>();
        obtenerNombresUnicos(scanner, numAmigos, nombresAmigos);

        System.out.println("\n--- Amigos Registrados: " + nombresAmigos);

        Map<String, String> parejas = generarParejasConMathRandom(nombresAmigos);

        mostrarResultados(parejas);
    }

    private static int obtenerNumeroAmigos(Scanner scanner) {
        int n = 0;
        do {
            System.out.println("¿Cuántos amigos entran en el juego? (Mínimo 2):");
            String input = scanner.nextLine();
            try {
                n = Integer.parseInt(input);
                if (n < 2) {
                    System.out.println("Debe haber al menos 2 amigos. Intenta otra vez.");
                }
            } catch (NumberFormatException e) {
                System.out.println("Entrada no válida. Introduce un número.");
                n = 0;
            }
        } while (n < 2);

        return n;
    }

    private static void obtenerNombresUnicos(Scanner scanner, int numAmigos, List<String> nombresAmigos) {
        int i = 1;
        while (i <= numAmigos) {
            System.out.print("Introduce el nombre del amigo " + i + ": ");
            String nombre = scanner.nextLine().trim();

            if (nombre.isEmpty()) {
                System.out.println("El nombre no puede estar vacío.");
                continue;
            }

            if (nombresAmigos.contains(nombre)) {
                System.out.println("El nombre '" + nombre + "' ya existe. No se permiten repetidos.");
            } else {
                nombresAmigos.add(nombre);
                i++;
            }
        }
    }

    private static Map<String, String> generarParejasConMathRandom(List<String> nombresAmigos) {
        Map<String, String> parejas = new HashMap<>();

        List<String> regaladosDisponibles = new ArrayList<>(nombresAmigos);

        for (String regalador : nombresAmigos) {
            String regalado = null;
            int indiceAleatorio;

            if (regaladosDisponibles.isEmpty()) {
                break;
            }

            do {
                indiceAleatorio = (int) (Math.random() * regaladosDisponibles.size());
                regalado = regaladosDisponibles.get(indiceAleatorio);
            } while (regalador.equals(regalado) && regaladosDisponibles.size() > 1);

            if (!regalador.equals(regalado)) {
                parejas.put(regalador, regalado);
                regaladosDisponibles.remove(indiceAleatorio);
            }
        }

        if (!regaladosDisponibles.isEmpty()) {
            String ultimoRegalado = regaladosDisponibles.get(0);
            String ultimoRegalador = null;

            for (String nombre : nombresAmigos) {
                if (!parejas.containsKey(nombre)) {
                    ultimoRegalador = nombre;
                    break;
                }
            }

            if (ultimoRegalador != null) {
                if (!ultimoRegalador.equals(ultimoRegalado)) {
                    parejas.put(ultimoRegalador, ultimoRegalado);
                } else {
                    Map.Entry<String, String> primeraPareja = parejas.entrySet().iterator().next();
                    String primerRegalador = primeraPareja.getKey();
                    String primerRegalado = primeraPareja.getValue();

                    parejas.put(ultimoRegalador, primerRegalado);
                    parejas.put(primerRegalador, ultimoRegalado);
                }
            }
        }

        return parejas;
    }

    private static void mostrarResultados(Map<String, String> parejas) {
        System.out.println("\nLas parejas obtenidas son:");
        for (Map.Entry<String, String> pareja : parejas.entrySet()) {
            System.out.println(pareja.getKey() + " -> " + pareja.getValue());
        }
        System.out.println("\n¡Proceso finalizado!");
    }
}
