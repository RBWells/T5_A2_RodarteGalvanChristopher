public class QuickSort {
    private static int intercabios;

     public static void OrdenarQuickSort(int[] array) {
        long tnicio, tfin;
        tnicio = System.nanoTime();
        if (array != null && array.length > 1) {
            quickSort(array, 0, array.length - 1);
        }
        tfin = System.nanoTime();
        System.out.println("Cantidad de intercambios: "+intercabios);
        System.out.println("Tiempo de ejecucion: " + (tfin - tnicio) + "Nanosegundos");
    }

    private static void quickSort(int[] array, int inicio, int fin) {
        if (fin <= inicio) {
            return;
        }

        int pivote = divicion(array, inicio, fin);

        quickSort(array, inicio, pivote - 1);
        quickSort(array, pivote + 1, fin);
    }

    private static int divicion(int[] array, int inicio, int fin) {
        int pivote = array[fin];
        int i = inicio - 1;

        for (int j = inicio; j <= fin; j++) {
            if (array[j] < pivote) {
                i++;
                int temp = array[i];
                array[i] = array[j];
                array[j] = temp;
                intercabios++;

            }
        }
        i++;
        int temp = array[i];
        array[i] = array[fin];
        array[fin] = temp;
        return i;
    }

}
