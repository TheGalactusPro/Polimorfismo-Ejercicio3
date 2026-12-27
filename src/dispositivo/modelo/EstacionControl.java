package dispositivo.modelo;


import java.util.ArrayList;

public class EstacionControl {
    private ArrayList<DispositivoIndustrial> dispositivos;

    public EstacionControl() {
        dispositivos = new ArrayList<>();
    }

    public void agregarDispositivo(DispositivoIndustrial d) {
        dispositivos.add(d);
    }

    public double calcularConsumoTotal() {
        double total = 0;

        for (DispositivoIndustrial d : dispositivos) {
            total += d.calcularConsumo();
        }

        return total;
    }

    public String generarReporteOperaciones() {
        String resultado = "";

        for (DispositivoIndustrial d : dispositivos) {
            resultado += d.mostrarInformacion() + "\n";
            resultado += d.ejecutarOperacion() + "\n";
            resultado += "Consumo: " + d.calcularConsumo() + "\n\n";
        }

        return resultado;
    }
}
