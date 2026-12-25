import java.util.Scanner;
public class reviw2 {
    
 public static void main(String[] args) {
        Scanner ler = new Scanner(System.in);
        int n1, n2;

        System.out.println("Digite o primeiro Numero: ");
        n1 = ler.nextInt ();
        System.out.println("\nDigite o segundo Numero: ");
        n2 = ler.nextInt();

        if(n1>n2){
            System.out.println("O primeiro numero ("+n1+") é maior que o segundo numero ("+n2+")");
        }else if(n1==n2){
            System.out.println("Os dois numeros são iguais: ("+n1+")");
        }else{
            System.out.println("O segundo numero ("+n2+") é maior que o primeiro numero ("+n1+")");
        }
        ler.close();

    }
}