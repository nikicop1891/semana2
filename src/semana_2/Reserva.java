package semana_2;

import java.util.ArrayList;

public class Reserva {

    private static int contadorReservas = 0;
    private int idReserva;
    private ArrayList<DetalleReserva> detalles;

    public Reserva() {
        //contadorReservas++;
        this.idReserva = contadorReservas;
        detalles = new ArrayList<>();
    }

    // 🔹 Sobrecarga de métodos

   /* public void agregarReserva(Sala sala) {
        agregarReserva(sala, 1); // por defecto 1 hora
    }*/

    public void agregarReserva(Sala sala, int horas) {
        if (horas <= 0) {
            throw new IllegalArgumentException("Las horas deben ser mayores que cero");
        }
        detalles.add(new DetalleReserva(sala, horas));
        idReserva++;/* aaas*/
    }

    public void agregarReserva(String nombreSala, double costoHora, int horas) {
        Sala sala = new Sala(nombreSala, costoHora);
        agregarReserva(sala, horas);
    }

    // 🔹 Calcular total
    public double calcularTotal() {
        double total = 0;
        for (DetalleReserva d : detalles) {
            total += d.calcularCosto();
        }
        return total;
    }

    // 🔹 Mostrar detalle
    public void mostrarDetalle() {
        System.out.println("Reserva N°: " + idReserva);
        for (DetalleReserva d : detalles) {
            System.out.println(d);
        }
        System.out.println("TOTAL: S/ " + calcularTotal());
    }

    // 🔹 Clase anidada
    class DetalleReserva {
        private Sala sala;
        private int horas;

        public DetalleReserva(Sala sala, int horas) {
            this.sala = sala;
            this.horas = horas;
        }

        public double calcularCosto() {
            return sala.getCostoPorHora() * horas;
        }

        @Override
        public String toString() {
            return "Sala: " + sala.getNombre() +
                   " | Horas: " + horas +
                   " | Subtotal: S/ " + calcularCosto();
        }
    }
}