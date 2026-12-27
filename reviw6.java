import java.util.Scanner;
public class reviw6 {
    public static void main(String[] args) {
        Scanner ler = new Scanner(System.in);
        String nome;
        int idade;
        int i, soma=0, nt, quant=0;
        float media;

        System.out.println("Digite o seu nome: ");
        nome=ler.nextLine();
        System.out.println("\nDigite sua idade: ");
        idade=ler.nextInt();
        ler.nextLine();

        System.out.println("\nDigite as 3 notas em ordem: ");
        for(i=0;i<3;i++){
            nt=ler.nextInt();
            soma+=nt;
            quant++;
        }
        media=soma/quant;

        System.out.println("\n\n-----------------------\nO aluno: "+nome+" de "+idade+" Anos de idade, tirou "+media+" na media final");
        if(media>=7.0){
            System.out.println("Situação: Aprovado");
        }else{
            System.out.println("Situação: Reprovado");
        }
        ler.close();
    }
}
