import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Cuenta cuenta = null;
        String tipoCuenta = ""; 
        String nombre = "";

        System.out.println("BANCO");

        while (true) {
            System.out.print("Tu nombre: ");
            nombre = sc.nextLine();

            System.out.print("1. Ahorros  2. Corriente  Elige: ");
            String opcion = sc.nextLine();

            if (opcion.equals("1")) {
                cuenta = new CuentaAhorros(nombre);
                tipoCuenta = "AHORROS";
                break;
            }
            if (opcion.equals("2")) {
                cuenta = new CuentaCorriente(nombre);
                tipoCuenta = "CORRIENTE";
                break;
            }
            System.out.println("Elige 1 o 2");
        }

        System.out.println("Cuenta creada para " + nombre);
        System.out.println("Saldo inicial: $0\n");

        while (true) {
            System.out.println("Saldo: $" + cuenta.getSaldo());
            System.out.println("1. Depositar");
            System.out.println("2. Retirar");
            System.out.println("3. Salir");
            System.out.print("Opcion: ");
            String op = sc.nextLine();

            if (op.equals("1")) {
                System.out.print("Monto: ");
                double m = Double.parseDouble(sc.nextLine());
                cuenta.depositar(m);

                if (tipoCuenta.equals("AHORROS")) {
                    System.out.println("Interes aplicado");
                }
            }

            else if (op.equals("2")) {
                System.out.print("Monto: ");
                double m = Double.parseDouble(sc.nextLine());
                boolean pudoRetirar = cuenta.retirar(m);

                if (pudoRetirar) {
                    if (cuenta.getSaldo() < 0) {
                        System.out.println("Estas en sobregiro");
                    }
                } else {
                    if (tipoCuenta.equals("AHORROS")) {
                        System.out.println("No hay saldo");
                    } else {
                        System.out.println("Limite de sobregiro");
                    }
                }
            }

            else if (op.equals("3")) {
                System.out.println("Chau " + nombre);
                break;
            }
        }
        sc.close();
    }
}