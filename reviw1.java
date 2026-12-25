import java.util.Scanner;
public class reviw1{
    public static void main(String[] args) {
        Scanner ler = new Scanner(System.in);
        int n1, n2, soma, sub;

        System.out.println("Digite o primeiro Numero: ");
        n1 = ler.nextInt ();

        System.out.println("\nDigite o segundo Numero: ");
        n2 = ler.nextInt();

        soma=(n1+n2);
        sub=(n1-n2);

        System.out.println("\nO primeiro numero digitado foi: "+n1+"\nO segundo numero digitado foi "+ n2);
        System.out.println("A soma foi: "+soma+"\nA subtração deles foi "+ sub);
        ler.close();
    }
}