import java.util.Scanner;

public class Operaciones {

    static final int MAX = 10;
    static String[] nombres = new String[MAX];
    static int[] hora = new int[MAX];
    static int[] idServicio = new int[MAX];
    static int total = 0;
    static boolean hayCupo = false;

    public static void agendar(Scanner sc) {
        if (total == MAX) {
            System.out.println("Agenda llena. No se pueden separar mas  cupos.");
            return;
        }

        nombres[total] = Validador.leerNombreValidado(sc, "Nombre del cliente: ");
        hora[total] = Validador.leerEnteroValidado(sc, "hora: ");
        while (Validador.horaOcupada(hora, total, hora[total])) {
            System.out.println("Esa hora ya se encuentra ocupada por otro cliente. Elige otra.");
            hora[total] = Validador.leerEnteroValidado(sc, "hora: ");
        }
        hora[total] = hora[total];
        idServicio[total] = Validador.leerEnteroValidado(sc, "id servicio: ");
        total++;
        System.out.println("agenda realizada correctamente.");
    }

    public static void listar() {
        if (total == 0) {
            System.out.println("Aun no hay reservas registradas.");
            return;
        }
        System.out.println("--- Reservas ---");
        for (int i = 0; i < total; i++) {
            System.out.println((i + 1) + ". " + nombres[i]
                    + " | hora: " + hora[i] + " | servicio: " + Validador.obtenerNombreServicio(idServicio[i])
                    + " | precio: "
                    + Validador.obtenerPrecioServicio(idServicio[i]));
        }
    }

    public static void cancelar(Scanner sc) {

        if (total == 0) {
            System.out.println("No hay reservas registradas para cancelar.");
            return;
        }
        // mostrar reservas
        listar();

        // Pedir el número de reserva
        int numeroReserva = Validador.leerEnteroValidado(sc, "Ingrese el numero de la reserva a cancelar: ");

        // 4. Validar que el número exista
        while (numeroReserva < 1 || numeroReserva > total) {
            System.out.println("Numero invalido. Debe elegir entre 1 y " + total + ".");
            numeroReserva = Validador.leerEnteroValidado(sc, "Ingrese el numero de la reserva a cancelar: ");
        }
        // Convertir el número del usuario
        int indiceBorrar = numeroReserva - 1;
        // Mover todo un lugar hacia la izquierda
        for (int i = indiceBorrar; i < total - 1; i++) {
            nombres[i] = nombres[i + 1];
            hora[i] = hora[i + 1];
            idServicio[i] = idServicio[i + 1];
        }
        nombres[total - 1] = null;
        hora[total - 1] = 0;
        idServicio[total - 1] = 0;

        // Reducir el contador de reservas activas
        total--;
        System.out.println("Reserva cancelada correctamente.");
    }

    public static void reporte() {

        if (total == 0) {
            System.out.println("Aun no hay reservas registradas para generar reporte.");
            return;
        }

        // Acumulador
        int dineroFacturado = 0;

        // Recorrer reservas y sumar precio
        for (int i = 0; i < total; i++) {
            dineroFacturado += Validador.obtenerPrecioServicio(idServicio[i]);
        }

        // Mostrar los resultados del día
        System.out.println("--- Reporte del Dia ---");
        System.out.println("Total de citas agendadas: " + total);
        System.out.println("Total dinero facturado: $" + dineroFacturado);
    }

}
