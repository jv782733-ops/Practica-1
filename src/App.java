import java.util.Scanner;

public class App {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        int[] datos = {12, -7, 25, 0, -15, 33, 19, -22, 5, 48, -3};

        int opcion;

        
            System.out.println("Ingresando a las opciones");
             System.out.print("Elige una opción: ");
            System.out.println("1. Probar ordenamientos");
            System.out.println("2. Salir");
            
            opcion = input.nextInt();

            if (opcion == 1) {

                System.out.print("Inserción ascendente?.Elija true or or false: ");
                boolean insercionAsc = input.nextBoolean();

                System.out.print("Shell ascendente?.Elija true or or false:  ");
                boolean shellAsc = input.nextBoolean();

                System.out.println("Arreglo principal:");
                mostrar(datos);

                
                Insercion.ordenar(datos, insercionAsc);
                Shell.ordenar(datos, shellAsc);

            } else if (opcion != 2) {
                System.out.println("Esta opcion no existe. Vuelva a intentarlo");
            }

         while (opcion != 2);

        System.out.println("Fin mucha gracias por preferirnos :).");
        input.close();
    }

    private static void mostrar(int[] arr) {
        for (int n : arr) {
            System.out.printf("%7d", n);
        }
        System.out.println();
    }
}
