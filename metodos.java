import java.util.Scanner;

public class metodos {
    final static Scanner LER = new Scanner(System.in);
    
    public static int lerNumInt(){
        int valor = LER.nextInt();
        return valor;
    }

    public static float lerNumFloat(){
        float valor = LER.nextFloat();
        return valor;
    }

    public static double lerNumDouble(){
        double valor = LER.nextDouble();
        return valor;
    }

    public static String lerString(){
        String string = LER.nextLine();
        return string;
    }

    public static int[] criarVetorAleatorio(){
        int tamanho = lerNumInt();
        int valorMax = lerNumInt();
        int [] vetor = new int[tamanho];

        for (int i = 0; i < tamanho; i++) {
            vetor[i] =  (int) (Math.random() * valorMax);
        }
        return vetor;
    }
}
