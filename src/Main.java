import java.util.Scanner;

public class Main {
    private static final Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        GestionPedidos gestion = new GestionPedidos();
        int opcion;

        do {
            mostrarMenu();
            opcion = leerEntero("Seleccione una opcion: ");

            switch (opcion) {
                case 1:
                    Pizza nueva = crearPizza();
                    gestion.registrarPizza(nueva);
                    System.out.println("Pedido registrado: " + nueva);
                    break;
                case 2:
                    Pizza deshecho = gestion.deshacer();
                    if (deshecho == null) {
                        System.out.println("No hay pedidos para deshacer.");
                    } else {
                        System.out.println("Pedido deshecho: " + deshecho);
                    }
                    break;
                case 3:
                    Pizza rehecho = gestion.rehacer();
                    if (rehecho == null) {
                        System.out.println("No hay pedidos para rehacer.");
                    } else {
                        System.out.println("Pedido rehecho: " + rehecho);
                    }
                    break;
                case 4:
                    Pizza actual = gestion.pedidoActual();
                    if (actual == null) {
                        System.out.println("No hay pedidos activos.");
                    } else {
                        System.out.println("Pedido actual: " + actual);
                    }
                    break;
                case 0:
                    System.out.println("Saliendo...");
                    break;
                default:
                    System.out.println("Opcion invalida.");
            }

            System.out.println();
        } while (opcion != 0);
    }

    private static void mostrarMenu() {
        System.out.println("=== Pizza-Track ===");
        System.out.println("1. Registrar Pizza");
        System.out.println("2. Deshacer (Undo)");
        System.out.println("3. Rehacer (Redo)");
        System.out.println("4. Mostrar Pedido Actual");
        System.out.println("0. Salir");
    }

    private static Pizza crearPizza() {
        String nombre = leerTextoNoVacio("Nombre de la pizza: ");
        String[] ingredientes = new String[3];
        for (int i = 0; i < 3; i++) {
            ingredientes[i] = leerTextoNoVacio("Ingrediente " + (i + 1) + ": ");
        }
        return new Pizza(nombre, ingredientes);
    }

    private static int leerEntero(String mensaje) {
        while (true) {
            System.out.print(mensaje);
            String input = scanner.nextLine().trim();
            try {
                return Integer.parseInt(input);
            } catch (NumberFormatException ex) {
                System.out.println("Ingrese un numero valido.");
            }
        }
    }

    private static String leerTextoNoVacio(String mensaje) {
        while (true) {
            System.out.print(mensaje);
            String input = scanner.nextLine().trim();
            if (!input.isEmpty()) {
                return input;
            }
            System.out.println("El texto no puede estar vacio.");
        }
    }
}
