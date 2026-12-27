package dispositivo.interfaz;
import dispositivo.modelo.*;

public class Main {
    public static void main(String[] args) {

        DispositivoIndustrial d1 = new SensorIndustrial(
                "S01", "Sensor de temperatura", true, 25.5, "Celsius"
        );

        DispositivoIndustrial d2 = new ActuadorIndustrial(
                "A01", "Motor industrial", true, 50.0
        );

        DispositivoIndustrial d3 = new ControladorIndustrial(
                "C01", "Controlador principal", true, 4
        );

        EstacionControl estacion = new EstacionControl();

        estacion.agregarDispositivo(d1);
        estacion.agregarDispositivo(d2);
        estacion.agregarDispositivo(d3);

        System.out.println(estacion.generarReporteOperaciones());

        System.out.println("Consumo total: "
                + estacion.calcularConsumoTotal());
    }
}
