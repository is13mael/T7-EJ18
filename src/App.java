public class App {
    public static void main(String[] args) throws Exception {
        int[] numeros = new int[10];

        //Números aleatorios 0 a 200
        for(int i = 0; i < numeros.length; i++){
            numeros[i] = (int)(Math.random()*201);
        }

        System.out.println("Array original:");
        verArray(numeros);

        int[] menores = new int[10];
        int[] mayores = new int[10];
        int contMenores =  0;
        int contMayores = 0;

        for(int i = 0; i < numeros.length; i++){
            if (numeros[i] <= 100) {
                menores[contMenores] = numeros[i];
                contMenores++;
            }else{
                mayores[contMayores] = numeros[i];
                contMayores++;
            }
        }

        //Creamos el array resultado alternando menores y mayores
        int[] resultado = new int[10];
        int indiceMenores = 0;
        int indiceMayores = 0;

        for(int i = 0; i < resultado.length; i++){
            if (i % 2 == 0) {
                //Posición par: colocamos un menor
                if (indiceMenores < contMenores) {
                    resultado[i] = menores[indiceMenores];
                    indiceMenores++;
                }else{
                    resultado[i] = mayores[indiceMayores];
                    indiceMayores++;
                }
            }else{
                //Posicion impar para los mayores
                if (indiceMayores < contMayores) {
                    resultado[i] = mayores[indiceMayores];
                    indiceMayores++;
                }else{
                    //Si no hay mayores, colocamos los menores
                    resultado[i] = menores[indiceMenores];
                    indiceMenores++;
                }
            }
        }

        System.out.println("Array resultado:");
        verArray(resultado);
    }

    //Metodo para mostrar array en formato tabla
    public static void verArray(int[] array){
        //Parte superior
        System.out.print("┌────────");
        for(int i = 0; i < array.length; i++){
            System.out.print("┬─────");
        }
        System.out.printf("┐%n");

        //Fila del índice
        System.out.print("| Índice ");
        for(int i = 0; i < array.length; i++){
            System.out.printf("| %-3d ", i);
        }
        System.out.printf("|%n");

        //Parte intermedia
        System.out.print("├────────");
        for(int i = 0; i < array.length; i++){
            System.out.print("├─────");
        }
        System.out.printf("┤%n");

        //Fila con los números
        System.out.print("| Valor  ");
        for(int i = 0; i < array.length; i++){
            System.out.printf("| %-3d ", array[i]);
        }
        System.out.printf("|%n");

        //Parte de abajo
        System.out.print("└────────");
        for(int i = 0; i < array.length; i++){
            System.out.print("┴─────");
        }
        System.out.printf("┘%n");
    }
}
