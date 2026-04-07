
package semana_2;

import java.util.Scanner;

public class SEMANA_2 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        try {
            Reserva reserva = new Reserva();

            System.out.print("¿Cuántas salas deseas reservar?: ");
            int cantidad = sc.nextInt();
            sc.nextLine(); // limpiar buffer

            for (int i = 1; i <= cantidad; i++) {
                System.out.println("\n--- Sala " + i + " ---");

                System.out.print("Ingrese nombre de la sala: ");
                String nombre = sc.nextLine();

                System.out.print("Ingrese costo por hora: ");
                double costo = sc.nextDouble();

                System.out.print("Ingrese cantidad de horas: ");
                int horas = sc.nextInt();
                sc.nextLine(); // limpiar buffer

                // 🔹 usamos sobrecarga
                reserva.agregarReserva(nombre, costo, horas);
            }

            System.out.println("\n===== DETALLE DE RESERVA =====");
            reserva.mostrarDetalle();

        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }

        sc.close();
    }
}