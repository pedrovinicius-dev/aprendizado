public class testegeral1 {
    public static void main(String[] args) {
        int idade = 10;
        String nome = "pedro";
        String curso = "ads";
        System.out.printf("meu nome é %s e minha idade é %s, e o meu curso é %s",nome,idade,curso);//printa sem pular linha(menos texto)
        System.out.println("\nmeu nome é "+nome+" e minha idade é "+idade+", e o meu curso é "+curso);//printa pulando linha
        System.out.print("meu nome é "+nome+" e minha idade é "+idade+", e o meu curso é "+curso+"\n");//printa iguaç println sem pular linha
        System.out.println(3);//printa numeros
        System.out.println(5 * 7);//efetua calculos

    /*variaveis java
    String - armazena texto, como "Olá". Os valores das cadeias são cercado por aspas duplas
    int - armazena inteiros (números inteiros), sem decimais, como 123 ou -123
    float - armazena números de vírgula flutuante, com decimais, como 19,99 ou -19,99
    char - armazena caracteres individuais, como 'A' ou 'B'. Os valores de carvão são cercados por aspas simples
    boolean - armazena valores com dois estados: verdadeiro ou falso
       */
        int x = 10,y=6,z=9;//declarar varias variaveis de mesmo tipo
        /*As regras gerais para nomear variáveis são:

Os nomes podem conter letras, dígitos, sublinhados e cifrões
Os nomes devem começar com uma letra
Os nomes devem começar com uma letra minúscula e não podem conter espaços em branco
Nomes também podem começar com $ e _
Os nomes são sensíveis a maiúsculas minúsculas ("myVar" e "myvar" são variáveis diferentes)
Palavras-chave reservadas (como palavras-chave do Java, como ou ) não podem ser usadas como nomesintboolean

         */
        final int valor = 15;//variavel imutavel, colocar "final" antes

        int numero = 15;
        numero = 10;
        System.out.println(numero);
    }
}