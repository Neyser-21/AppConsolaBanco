import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        //declaracioon de variables
        double saldoDisponible = 5990.65;
        String tipoCuenta = "Corriente";
        String cliente = "Antonio Banderas";
        int opcion = 0;

        System.out.println("******************************************");
        System.out.println(String.format("\nCliente: %s ", cliente));
        System.out.println(String.format("Tipo de cuenta: %s", tipoCuenta));
        System.out.println(String.format("Saldo disponible: %2f ", saldoDisponible));
        System.out.println("\n****************************************");
        String menu = """
                \n*** Escriba el número la opción deseada ***
                1 - Consultar el Saldo
                2 - Retirar
                3 - Depositar
                4 - Salir
                """;
        //System.out.println(menu);

        while(opcion != 4 ) {
            System.out.print(menu);
            opcion = sc.nextInt();
            switch (opcion)
            {
                case 1:
                    System.out.println("Su saldo actual es: "+ saldoDisponible);
                    break;
                case 2:
                    System.out.print("¿Cuanto es el monto desea retirar? ");
                    double retirar = sc.nextDouble();

                    if(retirar > saldoDisponible){
                        System.out.println("Saldo insificiente; Intente de nuevo :)");
                    }
                    else{
                    saldoDisponible = saldoDisponible - retirar;
                    System.out.println("Su saldo restante actualizado es " + saldoDisponible);
                    }
                    break;

                case 3:
                    System.out.printf("¿Cuanto desea depositar? ");
                    double deposito = sc.nextDouble();

                    saldoDisponible = saldoDisponible + deposito;
                    System.out.println("Su saldo restante actualizado es " + saldoDisponible);
                    break;
                case 4:
                    System.out.println("Gracias por hacer uso de nuestros servicios, nos vemos pronto :) ");
                    break;
                default:
                    System.out.println("Opción no válida, intente de nuevo...");
                    break;
            }
        }

        System.out.println("cerrada...");

    }
}