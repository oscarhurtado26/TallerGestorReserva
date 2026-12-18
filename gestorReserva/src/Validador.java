import java.util.Scanner;

public class Validador {

    // Método que solo lee un entero
    public static int leerEnteroValidado(Scanner sc, String mensaje) {
        while (true) {
            System.out.print(mensaje);
            if (sc.hasNextInt()) {
                int valor = sc.nextInt();
                sc.nextLine();

                if (mensaje.toLowerCase().contains("hora")) {
                    if (horaValida(valor)) {
                        return valor;
                    } else {
                        System.out.println("El horario en el que quiere reservar no esta permitido");
                    }
                } else if (mensaje.toLowerCase().contains("servicio")) {
                    if (servicioValido(valor)) {
                        return valor;
                    } else {
                        System.out.println("El servicio no es valido, debe ser 1, 2 o 3");
                    }
                } else {
                    return valor;
                }

            } else {
                System.out.println("Eso no es un numero entero. Intenta de nuevo.");
                sc.nextLine();

            }
        }
    }

    // Método que valida que no este vacio el nombre
    public static String leerNombreValidado(Scanner sc, String mensaje) {
        while (true) {
            System.out.print(mensaje);
            String nombre = sc.nextLine();
            if (nombreValido(nombre)) {
                return nombre.trim();
            }
            System.out.println("El nombre no puede estar vacio. Intenta de nuevo.");
        }
    }

    // metodo de validar hora
    public static boolean horaValida(int hora) {
        return hora >= 8 && hora <= 17;
    }

    // metodo de validar servicios
    public static boolean servicioValido(int servicio) {

        return servicio >= 1 && servicio <= 3;
    }

    // metodo de validar nombre usuario
    public static boolean nombreValido(String nombre) {
        return nombre != null && !nombre.trim().isEmpty();
    }


    //Método para saber el nombre según el código
    public static String obtenerNombreServicio(int servicio) {
        if (servicio == 1) {
            return "Corte de cabello";
        } else if (servicio == 2) {
            return "Tinte";
        } else if (servicio == 3) {
            return "Manicure";
        }
        return "Servicio desconocido";
    }

    //Método para saber el precio según el código
    public static int obtenerPrecioServicio(int servicio) {
        if (servicio == 1) {
            return 25000;
        } else if (servicio == 2) {
            return 60000;
        } else if (servicio == 3) {
            return 30000;
        }
        return 0;
    }
    // Método que verifica si la hora ya se encuentra ocupada
    public static boolean horaOcupada(int[] horasAgendadas, int contador, int horaNueva) {
        for (int i = 0; i < contador; i++) {
            if (horasAgendadas[i] == horaNueva) {
                return true; 
            }
        }
        return false;
    }

    

}