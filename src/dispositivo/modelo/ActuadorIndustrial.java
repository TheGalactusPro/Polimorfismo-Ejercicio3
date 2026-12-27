package dispositivo.modelo;

public class ActuadorIndustrial extends DispositivoIndustrial {
    private double potencia;

    public ActuadorIndustrial(String codigo, String nombre, boolean activo,
                              double potencia) {
        super(codigo, nombre, activo);
        this.potencia = potencia;
    }

    @Override
    public String ejecutarOperacion() {
        return "Actuador: ejecutando accion con potencia de " + potencia;
    }

    @Override
    public double calcularConsumo() {
        return potencia * 0.8;
    }
}
