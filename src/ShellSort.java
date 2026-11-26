public class ShellSort {
      public void OrdenamientoShellSort(int[] array) {
        long tniicio, tfiin;
        tniicio = System.nanoTime();
        int intercambios = 0;


        int saltos = array.length / 2;
        while (saltos > 0) {
            for (int i = saltos; i < array.length; i++) {
                int aux = array[i];
                int j = i;
                while (j >= saltos && array[j - saltos] > aux) {
                    array[j] = array[j - saltos];
                    j = j - saltos;
                    intercambios++;
                }
                array[j] = aux;
            }
            saltos = saltos / 2;
        }
        tfiin = System.nanoTime();
        System.out.println("Tiempo de jecucion: " + (tfiin - tniicio) + " nanosegundos");
        System.out.println("Cantidad de intercambios: " + intercambios);
    }
}
