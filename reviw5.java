import java.util.Scanner;
public class reviw5{
public static void main(String[] args) {
        Scanner ler = new Scanner(System.in);
        int i, n1, soma=0, quant=0;
        float media;

        System.out.println("Digite a cadeia de 5 numeros: ");
        for(i=0;i<5;i++){
            n1=ler.nextInt();
            soma+=n1;
            quant+=1;
        }
        media=soma/quant;
        System.out.println("\nA soma dos numeros é de: "+soma);
        System.out.println("\nA media dos numeros é de: "+media);
        ler.close();
    }
}