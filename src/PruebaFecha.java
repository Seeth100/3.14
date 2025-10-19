public class PruebaFecha {
    public static void main(String[] args) {
        Fecha fecha1 = new Fecha(10, 19, 2025);

        System.out.print("Fecha inicial: ");
        fecha1.mostrarFecha();

        fecha1.setMes(12);
        fecha1.setDia(25);
        fecha1.setAnio(2025);

        System.out.print("Fecha modificada: ");
        fecha1.mostrarFecha();
    }
}
