package cuentas;

public class Main {

    public static void main(String[] args) {
        double cantidadRetiro = 2000;
        double cantidadIngreso = 600;

        Cuenta cuentaVictor;
        cuentaVictor = new Cuenta("Antonio López", "1000-2365-85-1230456789", 2500);
        System.out.println(cuentaVictor.toString());
        System.out.println("\nEl saldo actual es: "+ cuentaVictor.getSaldo());

        try {
        	System.out.println("Retiramos " + 2000 + " en cuenta");
            cuentaVictor.retirar(2000);
        } catch (Exception e) {
            System.out.print("Fallo al retirar");
        }
        try {
            System.out.println("Ingresamos " + 600 + " en cuenta");
            cuentaVictor.ingresar(600);
        } catch (Exception e) {
            System.out.print("Fallo al ingresar");
        }

        System.out.println("El saldo actual es: "+ cuentaVictor.getSaldo());
    }
}