public class ServicioNotas {

    public double calcularPromedio(double pc1, double pc2, double parcial, double finalExamen) {
        return pc1 * 0.20 + pc2 * 0.20 + parcial * 0.25 + finalExamen * 0.35;
    }

    public String obtenerEstado(double promedio) {
        if (promedio >= 13) {
            return "Aprobado";
        } else {
            return "Desaprobado";
        }
    }

    public boolean requiereRecuperacion(double promedio) {
        return promedio >= 10 && promedio < 13;
    }
}
