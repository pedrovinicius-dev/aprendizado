public class math {
    public static void main(String[] args){
        //funções matemáticas
        int menor = 8;
        int maior = 10;
        int aleatorio = (int)(Math.random()* 151);

        System.out.println(Math.max(menor,maior));//retorna o maior valor
        System.out.println(Math.min(maior,menor));//retorna o menor valor
        System.out.println(Math.sqrt(16));//retorna a raiz quadrada
        System.out.println(Math.abs(-8));//retorna o valor absoluto(modulo)
        System.out.println(Math.pow(2,4));//potenciação
        System.out.println(Math.round(4.3));//arredonda pra o inteiro mais proximo
        System.out.println(Math.ceil(4.2));//arredonda para o maior inteiro mais proximo
        System.out.println(Math.floor(4.8));//arredonda para o menor inteiro mais proximo
        System.out.println(aleatorio);

    }
}