import java.util.Scanner;

// Clase Principal: menu interactivo para manejar la bandeja de documentos
public class Principal {

    public static void main(String[] args) {

        Scanner teclado = new Scanner(System.in);
        Pila bandeja = new Pila();  // Se crea la pila (bandeja de documentos)
        int opcion;

        do {
            System.out.println("\n===== Bandeja de Documentos =====");
            System.out.println("[1] Colocar documento (push)");
            System.out.println("[2] Retirar documento (pop)");
            System.out.println("[3] Ver documento superior (peek)");
            System.out.println("[4] Bandeja vacia? (isEmpty)");
            System.out.println("[5] Mostrar todos los documentos");
            System.out.println("[0] Salir");
            System.out.print("Opcion: ");
            opcion = teclado.nextInt();
            teclado.nextLine(); // Limpiar el buffer del scanner

            switch (opcion) {
                case 1:
                    System.out.print("Nombre del documento: ");
                    String nombre = teclado.nextLine();
                    bandeja.push(nombre);
                    break;
                case 2:
                    bandeja.pop();
                    break;
                case 3:
                    bandeja.peek();
                    break;
                case 4:
                    if (bandeja.isEmpty()) {
                        System.out.println("Si, la bandeja esta vacia.");
                    } else {
                        System.out.println("No, la bandeja tiene documentos.");
                    }
                    break;
                case 5:
                    bandeja.mostrar();
                    break;
                case 0:
                    System.out.println("Saliendo del sistema...");
                    break;
                default:
                    System.out.println("Opcion no valida.");
            }

        } while (opcion != 0);

        teclado.close();
    }
}
