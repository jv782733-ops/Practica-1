public class Shell {
    public static int[] ordenar(int[] array, boolean ascendente) {

        int[] datos = array.clone();

        int comparaciones = 0;
        int cambios = 0;
        int iteraciones = 0;

        System.out.println("\n=== SHELL===\n");
        imprimirArreglo("Inicio", datos);

        int n = datos.length;

    
        for (int gap = n / 2; gap > 0; gap /= 2) {

            System.out.println("\nGap actual: " + gap);

            for (int i = gap; i < n; i++) {

                int valorAc = datos[i];
                int posicionamiento = i;

                while (posicionamiento >= gap) {

                    comparaciones++;

                    boolean debeMover =
                        ascendente
                            ? datos[posicionamiento - gap] > valorAc
                            : datos[posicionamiento - gap] < valorAc;

                    if (!debeMover) break;

                    datos[posicionamiento] = datos[posicionamiento - gap];
                    posicionamiento -= gap;

                    cambios++;
                }

                datos[posicionamiento] = valorAc;
                iteraciones++;

                imprimirArreglo("Paso", datos);
            }
        }

        System.out.println("\nOrdenamiento final");
        imprimirArreglo("Final", datos);

        System.out.println("\nResumen:");
        System.out.println("Comparaciones: " + comparaciones);
        System.out.println("Movimientos: " + cambios);
        System.out.println("Iteraciones: " + iteraciones);

        return new int[]{comparaciones, cambios, iteraciones};
    }

    private static void imprimirArreglo(String etiqueta, int[] arr) {
        System.out.printf("%-8s", etiqueta);
        for (int num : arr) {
            System.out.printf("%5d", num);
        }
        System.out.println();
    }
}
