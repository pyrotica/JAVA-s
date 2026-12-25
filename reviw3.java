import java.util.Scanner;
public class reviw3 {
    
 public static void main(String[] args) {
        Scanner ler = new Scanner(System.in);
        float n1, n2, soma, sub, div, mult;

        System.out.println("Digite o primeiro Numero: ");
        n1 = ler.nextFloat();

        System.out.println("\nDigite o segundo Numero: ");
        n2 = ler.nextFloat();

        soma=(n1+n2);
        sub=(n1-n2);
        mult=(n1*n2);
        div=(n1/n2);

        System.out.println("\nO primeiro numero digitado foi: "+n1+"\nO segundo numero digitado foi "+ n2);
        System.out.println("\nA soma foi: "+soma+"\nA subtração deles foi "+ sub);
        if(n1==0){
            System.out.println("\nA multiplicação foi: "+mult);
            System.out.println("\nNÃO EXISTE DIVISÃO DE 0");
        }else{
            System.out.println("\nA multiplicação foi: "+mult+"\nA divisão deles foi "+ div);
        }
        ler.close();
    }
}