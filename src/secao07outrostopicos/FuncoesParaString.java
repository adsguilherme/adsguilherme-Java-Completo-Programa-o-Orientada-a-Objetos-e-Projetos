package secao07outrostopicos;

public class FuncoesParaString {

    public static void main(String[] args) {

        String original = "abcde FGHIJ ABC abc DEFG    ";

        String s01 = original.toLowerCase(); // Converte string para minúsculo
        String s02 = original.toUpperCase(); // Coverte string para maiúsculo
        String s03 = original.trim(); // Remove espaços
        String s04 = original.substring(2); // Cria uma nova string apartir da posição informada. Nesse caso o número 2 representar a posição. Ou seja, vai criar a string apartir da letra c (posição 2)
        String s05 = original.substring(2, 9); // Vai recordar parte da string, nesse caso vai retornar: |cde FGH|. Ou seja, pegou os valores da posição 2 até 9.
        String s06 = original.replace('a', '@'); // Substituir um caracterer por outro. Nesse caso todo 'a' será substituído por '@'.
        String s07 = original.replace("abc", "*"); // Substituir todo abc por * .

        int i = original.indexOf("bc"); // Irá retornar index/posição 1
        int j = original.lastIndexOf("bc"); // Irá retornar index/posição 17

        System.out.println("Original:           " + "|" + original + "|");
        System.out.println("toLowerCase:        " + "|" + s01 + "|");
        System.out.println("toUpperCase:        " + "|" + s02 + "|");
        System.out.println("trim:               " + "|" + s03 + "|");
        System.out.println("substring(2):       " + "|" + s04 + "|");
        System.out.println("substring(2,9):     " + "|" + s05 + "|");
        System.out.println("replace('a','@'):   " + "|" + s06 + "|");
        System.out.println("replace('abc','*'): " + "|" + s07 + "|");

        System.out.println("indexOf 'bc':       " + i);
        System.out.println("lastIndexOf 'bc':   " + j);

        // Vetor veremos em outro momento, porém para o uso do split foi utilizado o uso de vetor
        String s = "potato apple lemon";
        String[] vect = s.split(" "); // Split recorta o string. Jogando cada string em partes dentro de cada variável. Aqui tem que fazer o uso do espaço " ", paraque cada vetor receba a palavra. Se não usar o espaço o vetor irá retornar p o t , pegando as 3 posições da string potato.
        System.out.println(vect[0]);
        System.out.println(vect[1]);
        System.out.println(vect[2]);
    }
}
