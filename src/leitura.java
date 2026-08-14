import java.util.Scanner;//obrigatorio para leitura funcionar
public class leitura{
    public static void main(String[] args){
    Scanner ler = new Scanner(System.in);//obrigatorio para leitura funcionar, definir nome da função de leitura
    System.out.println("SISTEMA DE CADASTRO EAJ:");
    System.out.print("Digite seu nome: ");
    String nome = ler.nextLine();
    System.out.print("Digite sua idade: ");
    int idade = Integer.parseInt(ler.nextLine());//converte string em int, para limpar o buffer com nextline, leituras normais como nextint dariam bugs
    System.out.print("Digite seu curso: ");
    String curso = ler.nextLine();
    System.out.print("Digite seu período: ");
    int periodo = Integer.parseInt(ler.nextLine());//

    System.out.printf("Nome: %s\nidade: %s\ncurso: %s\nperiodo: %s",nome,idade,curso,periodo);

    String palavra;

    palavra = ler.nextLine();




    ler.close();
    }
}