package dispositivo.modelo;


public class SensorIndustrial extends DispositivoIndustrial {
    private double lectura;
    private String unidad;

    public SensorIndustrial(String codigo, String nombre, boolean activo,
                            double lectura, String unidad) {
        super(codigo, nombre, activo);
        this.lectura = lectura;
        this.unidad = unidad;
    }

    @Override
    public String ejecutarOperacion() {
        return "Sensor: lectura actual = " + lectura + " " + unidad;
    }

    @Override
    public double calcularConsumo() {
        return 10.0;
    }
}