import java.util.Scanner;

public class Menu {

    public static void mostrar() {
        System.out.println();
        System.out.println("=== GESTOR DE RESERVA ===");
        System.out.println("1. Agendar ");
        System.out.println("2. Listar reservas ");
        System.out.println("3. Cancelar Reserva ");
        System.out.println("4. Ver reporte de reserva ");
        System.out.println("5. Salir");
    }

    public static int leerOpcion(Scanner sc) {
        return Validador.leerEnteroValidado(sc, "Elige una opcion: ");
    }
}