import java.util.Arrays;
import java.util.Random;

public class test_BubbleMethod {
    public static void main(String[] args) throws Exception {
        bubblePrime bubble = new bubblePrime();
        Random rand = new Random();

        int[] vectorOne = new int[1000];
        int[] copiaOne1 = Arrays.copyOf(vectorOne, vectorOne.length);
        int[] copiaOne2 = Arrays.copyOf(vectorOne, vectorOne.length);

        int[] vectorTwo = new int[10000];
        int[] copiaTwo1 = Arrays.copyOf(vectorTwo, vectorTwo.length);
        int[] copiaTwo2 = Arrays.copyOf(vectorTwo, vectorTwo.length);

        int[] vectorThree = new int[100000];
        int[] copiaThree1 = Arrays.copyOf(vectorThree, vectorThree.length);
        int[] copiaThree2 = Arrays.copyOf(vectorThree, vectorThree.length);

        int[] vectorFour = new int[1000000];
        int[] copiaFour1 = Arrays.copyOf(vectorFour, vectorFour.length);
        int[] copiaFour2 = Arrays.copyOf(vectorFour, vectorFour.length);

        for (int i = 0; i < vectorOne.length; i++) {
            int randomOne = rand.nextInt(vectorOne.length) + 1;
            vectorOne[i] = randomOne;
            copiaOne1[i] = randomOne;
            copiaOne2[i] = randomOne;

        }
        for (int i = 0; i < vectorTwo.length; i++) {
            int randomTwo = rand.nextInt(vectorTwo.length) + 1;
            vectorTwo[i] = randomTwo;
            copiaTwo1[i] = randomTwo;
            copiaTwo2[i] = randomTwo;

        }
        for (int i = 0; i < vectorThree.length; i++) {
            int randomThree = rand.nextInt(vectorThree.length) + 1;
            vectorThree[i] = randomThree;
            copiaThree1[i] = randomThree;
            copiaThree2[i] = randomThree;

        }
        for (int i = 0; i < vectorFour.length; i++) {
            int randomFour = rand.nextInt(vectorFour.length) + 1;
            vectorFour[i] = randomFour;
            copiaFour1[i] = randomFour;
            copiaFour2[i] = randomFour;
        }
        /*
        ================
            Quiatar lo quemantdado a cada metodo para realizar laprueva
        ===============
        */


/* 
     System.out.println("=== METODO DE BURBUJA 1 ===");
        System.out.println("===========================");
        System.out.println("Vector desordenado 1: ");
        System.out.println(Arrays.toString(vectorOne));
        bubble.bubbleOne(vectorOne);
        System.out.println("\nVector Ordenado: " + Arrays.toString(vectorOne));
        System.out.println("==================================================");
        System.out.println("\nVector desordenado 2: " + Arrays.toString(vectorTwo));
        bubble.bubbleOne(vectorTwo);
        System.out.println("\nVector Ordenado: " + Arrays.toString(vectorTwo));
        System.out.println("=====================================================");
        System.out.println("\nVector Desordenado 3: " + Arrays.toString(vectorThree));
        bubble.bubbleOne(vectorThree);
        System.out.println("Vector Ordenado: " + Arrays.toString(vectorThree));
        System.out.println("=====================================================");
        System.out.println("\nVector Desordenado 4: " + Arrays.toString(vectorFour));
        bubble.bubbleOne(vectorFour);
        System.out.println("Vector Ordenado: " + Arrays.toString(vectorFour));
        System.out.println("=====================================================");
        System.out.println("=====================================================");
        System.out.println("== METODO DE BURBUJA 2 ==");
        System.out.println("\nVector Desordenado 1: " + Arrays.toString(copiaOne1));
        bubble.bubbleTwo(copiaOne1);
        System.out.println("Vector Ordenado: " + Arrays.toString(copiaOne1));
        System.out.println("=====================================================");
        System.out.println("\nVector Desordenado 2: " + Arrays.toString(copiaTwo1));
        bubble.bubbleTwo(copiaTwo1);
        System.out.println("Vector Ordenado: " + Arrays.toString(copiaTwo1));
        System.out.println("=====================================================");
        System.out.println("\nVector Desordenado 3: " + Arrays.toString(copiaThree1));
        bubble.bubbleTwo(copiaThree1);
        System.out.println("Vector Ordenado: " + Arrays.toString(copiaThree1));
        System.out.println("=====================================================");
        System.out.println("\nVector Desordenado 4: " + Arrays.toString(copiaFour1));
        bubble.bubbleTwo(copiaFour1);
        System.out.println("Vector Ordenado: " + Arrays.toString(copiaFour1));
        System.out.println("=====================================================");
        System.out.println("=====================================================");
        
        System.out.println("== METODO DE BURBUJA 3 ==");
        System.out.println("\nVector Desordenado 1: " + Arrays.toString(copiaOne2));
        bubble.bubbleThree(copiaOne2);
        System.out.println("Vector Ordenado: " + Arrays.toString(copiaOne2));
        System.out.println("=====================================================");
        /*System.out.println("\nVector Desordenado 2: " + Arrays.toString(copiaTwo2));
        bubble.bubbleThree(copiaTwo2);
        System.out.println("Vector Ordenado: " + Arrays.toString(copiaTwo2));
        System.out.println("=====================================================");
        System.out.println("\nVector Desordenado 3: " + Arrays.toString(copiaThree2));
        bubble.bubbleThree(copiaThree2);
        System.out.println("Vector Ordenado: " + Arrays.toString(copiaThree2));
        System.out.println("=====================================================");
       System.out.println("\nVector Desordenado 4: " + Arrays.toString(copiaFour2));
        bubble.bubbleThree(copiaFour2);
        System.out.println("Vector Ordenado: " + Arrays.toString(copiaFour2));
        System.out.println("=====================================================");
        System.out.println("=====================================================");  
        
        System.out.println("=== METODO DE ORDENAMIENTO QUICKSORT ===");
        System.out.println("Vector 1:");
        System.out.println("VECTOR desordenado: "+Arrays.toString(copiaOne1));
        QuickSort.OrdenarQuickSort(copiaOne1);
        System.out.println("Vector ordenado: "+Arrays.toString(copiaOne1));

        System.out.println("\n\n\nVector 2:");
        System.out.println("VECTOR desordenado: "+Arrays.toString(copiaTwo1));
        QuickSort.OrdenarQuickSort(copiaTwo1);
        System.out.println("Vector ordenado: "+Arrays.toString(copiaTwo1));

        System.out.println("\n\n\nVector 3:");
        System.out.println("VECTOR desordenado: "+Arrays.toString(copiaThree1));
        QuickSort.OrdenarQuickSort(copiaThree1);
        System.out.println("Vector ordenado: "+Arrays.toString(copiaThree1));

        System.out.println("\n\n\nVector 4:");
        System.out.println("VECTOR desordenado: "+Arrays.toString(copiaFour1));
        QuickSort.OrdenarQuickSort(copiaFour1);
        System.out.println("Vector ordenado: "+Arrays.toString(copiaFour1));

        System.out.println("=====================================================");
        System.out.println("=====================================================");  
         ShellSort ser=new ShellSort();
        System.out.println("=== METODO DE ORDENAMIENTO SHELL SORT ====");
        System.out.println("Vector 1: ");
        System.out.println("Vector desordenado: "+Arrays.toString(copiaOne1));
        ser.OrdenamientoShellSort(copiaOne1);
        System.out.println("Vector ordenado: "+Arrays.toString(copiaOne1));

        System.out.println("Vector 2: ");
        System.out.println("Vector desordenado: "+Arrays.toString(copiaTwo1));
        ser.OrdenamientoShellSort(copiaTwo1);
        System.out.println("Vector ordenado: "+Arrays.toString(copiaTwo1));
        
        System.out.println("Vector 3: ");
        System.out.println("Vector desordenado: "+Arrays.toString(copiaThree1));
        ser.OrdenamientoShellSort(copiaThree1);
        System.out.println("Vector ordenado: "+Arrays.toString(copiaThree1));

        System.out.println("Vector 4: ");
        System.out.println("Vector desordenado: "+Arrays.toString(copiaFour1));
        ser.OrdenamientoShellSort(copiaFour1);
        System.out.println("Vector ordenado: "+Arrays.toString(copiaFour1));*/

        System.out.println("================================================");
        System.out.println("================================================");
        System.out.println("=================METODO RADIX=====");
        System.out.println("Vector 1: ");
        System.out.println("Vector desordenado: "+Arrays.toString(copiaOne1));
        MetodoRadix.ordenamientoRadix(copiaOne1);
        System.out.println("Vector ordenado: "+Arrays.toString(copiaOne1));

        System.out.println("Vector 2: ");
        System.out.println("Vector desordenado: "+Arrays.toString(copiaTwo1));
        MetodoRadix.ordenamientoRadix(copiaTwo1);
        System.out.println("Vector ordenado: "+Arrays.toString(copiaTwo1));

        System.out.println("Vector 3: ");
        System.out.println("Vector desordenado: "+Arrays.toString(copiaThree1));
        MetodoRadix.ordenamientoRadix(copiaThree1);
        System.out.println("Vector ordenado: "+Arrays.toString(copiaThree1));

        System.out.println("Vector 4: ");
        System.out.println("Vector desordenado: "+Arrays.toString(copiaFour1));
        MetodoRadix.ordenamientoRadix(copiaFour1);
        System.out.println("Vector ordenado: "+Arrays.toString(copiaFour1));

        


    }
}
