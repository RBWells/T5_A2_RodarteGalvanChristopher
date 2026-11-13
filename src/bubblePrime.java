public class bubblePrime {

    public void bubbleOne(int[] array) {
        int intercambios = 0;
        long tInicio, tFin;
        tInicio = System.nanoTime();

        int aux;
        for (int i = 1; i < array.length - 1; i++) {
            for (int j = 0; j < array.length - i; j++) {
                if (array[j] > array[j + 1]) {
                    aux = array[j];
                    array[j] = array[j + 1];
                    array[j + 1] = aux;
                    intercambios++;
                }
            }
        }
        tFin = System.nanoTime();
        System.out.println("Cantidad de intercambios: " + intercambios);
        System.out.println("Tiempo de ejecucion: " + (tFin - tInicio) + " Nanosegundos");
    }

    public void bubbleTwo(int[] array) {
        int i = 1;
        long tInicio, tFin;
        int intercambios = 0;
        int aux;
        boolean ordenado = false;
        tInicio = System.nanoTime();

        while ((i < array.length) && (ordenado == false)) {
            ordenado = true;
            i = i + 1;

            for (int j = 0; j < array.length - i; j++) {
                if (array[j] > array[j + 1]) {
                    ordenado = false;

                    aux = array[j];
                    array[j] = array[j + 1];
                    array[j + 1] = aux;

                    intercambios++;
                }
            }
        }
        tFin = System.nanoTime();
        System.out.println("Cantidad de intercambios: " + intercambios);
        System.out.println("Tiempo de ejecucion: " + (tFin - tInicio) + " Nanosegundos");
    }

    public void bubbleThree(int[] array) {
        int i = 1;
        long tInicio = 0, tFin = 0;
        int intercambios = 0;
        int aux;
        boolean ordenado = false;
        tInicio = System.nanoTime();
        do {
            i = i + 1;
            for (int j = 0; j < array.length - i; j++) {
                if (array[j] > array[j + 1]) {
                    ordenado = false;

                    aux = array[j];
                    array[j] = array[j + 1];
                    array[j + 1] = aux;

                    intercambios++;
                }
            }

        } while (i <= array.length - 1 && ordenado == false);
        tFin = System.nanoTime();
        System.out.println("Cantidad de intercambios: ");
        System.out.println("Tiempo de ejecucion: " + (tFin - tInicio) + " Nanosegundos");
    }
}
