import java.util.Scanner;
public class condicional {
    public static void main(String[] args){
        Scanner ler = new Scanner(System.in);

        System.out.println("Digite o primeiro número:");
        int y = Integer.parseInt(ler.nextLine());
        System.out.println("Digite o segundo número:");
        int x = Integer.parseInt(ler.nextLine());
        if(x>y){
            System.out.println("o maior é: "+x);
        }else{
            System.out.println("o maior é: "+y);
        }

    }
}