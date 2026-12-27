package dispositivo.modelo;


public class ControladorIndustrial extends DispositivoIndustrial {
    private int canales;

    public ControladorIndustrial(String codigo, String nombre, boolean activo,
                                 int canales) {
        super(codigo, nombre, activo);
        this.canales = canales;
    }

    @Override
    public String ejecutarOperacion() {
        return "Controlador: administrando " + canales + " canales";
    }

    @Override
    public double calcularConsumo() {
        return canales * 2.0;
    }
}