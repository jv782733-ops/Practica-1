public class Insercion {
    public static int[] ordenar(int[] array, boolean ascendente) {

        int[] datos = array.clone();

        int comparaciones = 0;
        int cambios = 0;
        int iteraciones = 0;

        System.out.println("\n====INSERCIÓN====\n");
        imprimir("Inicio", datos);

        for (int i = 1; i < datos.length; i++) {

            int valor = datos[i];
            int posicion = i - 1;

            while (posicion >= 0) {

                comparaciones++;

                boolean mover ;
                    if(ascendente){
                        mover= datos[posicion] > valor;
                    }else{
                        mover =  datos[posicion] < valor;
                    }
                        
                        

                if (!mover) break;

                datos[posicion + 1] = datos[posicion];
                posicion--;

                cambios++;
            }

            datos[posicion + 1] = valor;
            iteraciones++;

            imprimir("Paso", datos);
        }

        System.out.println("\n Ordenamiento final");
        imprimir("Final", datos);

        System.out.println("\nResumen:");
        System.out.println("Comparaciones: " + comparaciones);
        System.out.println("Movimientos: " + cambios);
        System.out.println("Iteraciones: " + iteraciones);

        return new int[]{comparaciones, cambios, iteraciones};
    }

    private static void imprimir(String etiqueta, int[] arr) {
        System.out.printf("%-8s", etiqueta);
        for (int num : arr) {
            System.out.printf("%7d", num);
        }
        System.out.println();
    }
}
