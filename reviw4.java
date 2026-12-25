import java.util.Scanner;
public class reviw4 {
    public static void main(String[] args) {
        Scanner ler = new Scanner(System.in);
        int i, n1, soma=0;

        System.out.println("Digite a cadeia de 5 numeros: ");
        for(i=0;i<5;i++){
            n1=ler.nextInt();
            soma+=n1;
        }
        System.out.println("\nA soma dos numeros é de: "+soma);
        ler.close();
    }
}
