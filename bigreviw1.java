import java.util.Scanner;

public class bigreviw1 {
     public static void main(String[] args) {
        Scanner ler = new Scanner(System.in);
        float n1, n2, soma, sub, sv, div, mult;
        int op, quant;

        System.out.println("Digite o primeiro Numero: ");
        n1 = ler.nextFloat();
        System.out.println("\nDigite o segundo Numero: ");
        n2 = ler.nextFloat();

        System.out.println("""
            \n
            Digite uma das opções acima

            1 - Soma
            2 - Subtração
            3 - Divisão
            4 - Multiplicação
            5 - Exponencial (referente ao 1° numero)
        """);
        op=ler.nextInt();
        switch (op) {
            case 1:
                soma=(n1+n2);
                System.out.println("A soma dos numeros é: "+soma);
                break;
            case 2:
                sub=(n1-n2);
                System.out.println("A subtração dos numeros é: "+sub);
                break;
            case 3:
                if(n1==0){
                    System.out.println("NÃO EXISTE DIVISÃO DE 0");
                    break;
                }else{
                    div=(n1/n2);
                    System.out.println("A divisão dos numeros é: "+div);
                    break;
                }
            case 4:
                mult=(n1*n2);
                System.out.println("A multiplicação dos numeros é: "+mult);
                break;
            case 5:
                System.out.println("Digite a quantidade do exponencial deve seguir: ");
                quant = ler.nextInt();
                sv=n1;
                for (int i=1; i<quant;i++){
                    sv*=n1;
                }
                System.out.println("O exponencial de ("+n1+") "+quant+" vezes, é de: "+ sv);
                break;
            default:
                System.out.println("Opção ivalida");
                break;
                
        }
        ler.close();

    }
}
