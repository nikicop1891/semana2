package semana_2;

public class Sala {
    private String nombre;
    private double costoPorHora;

    public Sala(String nombre, double costoPorHora) {
        this.nombre = nombre;
        this.costoPorHora = costoPorHora;
    }

    public String getNombre() {
        return nombre;
    }

    public double getCostoPorHora() {
        return costoPorHora;
    }
}
