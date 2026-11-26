public class MetodoRadix {
    public static void ordenamientoRadix(int[] numeros){
        long tinicio, ttfin;
        int intercambios=0;
        tinicio=System.nanoTime();
        
        int maxValor=numeros[0];
        for (int i = 0; i < numeros.length; i++) {

            int nu=numeros[i];
            if (nu >maxValor) {
                maxValor=nu;
            }
        }
        int exp=1;
        int[]contador=new int[10];
        int[][]cajitas=new int[10][numeros.length];

        while (maxValor/exp > 0) {
            
            for (int i = 0; i < numeros.length; i++) {
                int num=numeros[i];
                int digito=(num/exp)%10;

                cajitas[digito][contador[digito]]=num;
                contador[digito]++;

            }
            int indice=0;

            for (int filas = 0; filas < 10; filas++) {
                for (int col = 0; col < contador[filas]; col++) {
                    numeros[indice]=cajitas[filas][col];
                    indice++;
                }
                contador[filas]=0;
            }
            exp*=10;
            intercambios++;
        }
        ttfin=System.nanoTime();
        System.out.println("Tiempo de ejecucion: "+(ttfin-tinicio));
        System.out.println("Intercambios: "+intercambios);


    }
}
