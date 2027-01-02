import java.util.Scanner;
public class reviw7 {
    public static void main(String[] args) {
        Scanner ler = new Scanner(System.in);
        int num;
        int soma=0;

        System.out.println("Digite 0 pra terminar o codigo e amostrar a soma total");
        System.out.println("Digite a cadeia de numeros ");
        do{
            num=ler.nextInt();
            soma+=num;

            if(num==0){
                break;
            }
    }while(num!=0);

    System.out.println("Soma total: "+soma);
    ler.close();
    }
}
