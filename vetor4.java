import java.util.Scanner;

public class vetor4 {
    final static Scanner LER = new Scanner(System.in);
    public static void main(String[] args) {
        


    }                
    




    
// segunda parte da aula.
public static void dobrarCasinhasVetor(){
    int [] vetor = criarVetorAleatorio();

    for (int i = 0; i < vetor.length; i++) {
        vetor[i] *= 2;
    }
}


public static void concatenarVetor(){
    int tamanho1 = lerNumInt();
    int tamanho2 = lerNumInt();
    int tamanho3 = tamanho1 + tamanho2;
    int [] vetor1 = new int[tamanho1];
    int [] vetor2 = new int[tamanho2];
    int [] vetor3 = new int[tamanho3];

    for (int i = 0; i < tamanho1; i++) {
        vetor1[i] = lerNumInt();
    }
    for (int i = 0; i < tamanho2; i++) {
        vetor2[i] = lerNumInt();
    }

    for (int i = 0; i < tamanho1; i++) {
        vetor3[i] = vetor1[i];
    }
    for (int i = 0; i < tamanho2; i++) {
        vetor3[i + tamanho1] = vetor2[i];
    }

    for (int i = 0; i < vetor3.length; i++) {
        System.out.println(vetor3[i]);
    }
}


//primeira parte da aula.
    public static void imprimirVetorAleatorio(){
        int [] vetor2 = criarVetorAleatorio();
        for (int i = 0; i < vetor2.length; i++) {
            System.out.println(vetor2);
        }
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

    public static int lerNumInt(){
        int valor = LER.nextInt();
        return valor;
    } 
}



