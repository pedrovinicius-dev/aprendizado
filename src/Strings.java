public class Strings {
    public static void main(String[] args){
        String palavra = "constitucional";
        String palavrao = "CONSTITUCIONAL";
        String espaço = "   ola como vai"   ;
        System.out.println(palavra.length());//tamanho
        System.out.println(palavra.toUpperCase());//maiusculo
        System.out.println(palavrao.toLowerCase());//minusculo
        System.out.println(palavra.indexOf("ti"));//localização de uma palavra/caracter
        System.out.println(palavra.charAt(2));//identifica o caracter em determinada posição

        System.out.println(palavra.equals(palavrao));//verifica se uma string é igual a outra

        System.out.println(espaço);
        System.out.println(espaço.replaceAll(" ",""));//troca todos os espaços por vazio, serve para replace qualquer coisa
        System.out.println(espaço.trim());//tira espaços antes e depois da frase
    }
}
