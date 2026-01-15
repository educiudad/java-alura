import java.util.Scanner;
import java.util.Random;

public class OutroLoop {
    public static void main(String[] args) {
        Scanner leitura = new Scanner(System.in);
        double mediaAvaliacao = 0;
        double nota = 0;
        int totalDeNotas = 0;

        while (nota != -1) {
            System.out.println("diga sua avaliacao para o filme e -1 para encerrar");
            nota = leitura.nextDouble();
            if (nota != -1) {
                mediaAvaliacao += nota;
                totalDeNotas++;
            }
        }
        System.out.println("media de avaliação" + mediaAvaliacao / totalDeNotas);
    }
}

                                                        /*  meu codigo*/
class JogoAdivinha {
    public static void main(String[] args) {
       int numero = new Random().nextInt(100);
       Scanner leitura = new Scanner(System.in);
        System.out.println("chute um numero e veja se consegue adivinhar o que e uescolhi");
       int chute =  leitura.nextInt();
       while (chute != numero) {
            if (chute > numero) {
                System.out.println("o numero é menor que o que vc chutou fale outro:");
                chute = leitura.nextInt();
            }else if (chute < numero) {
                System.out.println("o numero é maior que o que vc chutou fale outro:");
                chute = leitura.nextInt();
            }
                System.out.println("PARABENS VC ACERTOU O CHUTE");

       }
    }
}

                                                               /* codigo certo*/


class JogoAdivinhacao {

    public static void main(String[] args) {
        Scanner leitor = new Scanner(System.in);
        int numeroGerado = new Random().nextInt(100); // gera um número aleatório entre 0 e 100
        int tentativas = 0;
        int numeroDigitado = 0;

        while (tentativas < 5) {
            System.out.print("Digite um número entre 0 e 100: ");
            numeroDigitado = leitor.nextInt();
            tentativas++;

            if (numeroDigitado == numeroGerado) {
                System.out.println("Parabéns, você acertou o número em " + tentativas + " tentativas!");
                break; // interrompe o loop while
            } else if (numeroDigitado < numeroGerado) {
                System.out.println("O número digitado é menor que o número gerado.");
            } else {
                System.out.println("O número digitado é maior que o número gerado.");
            }
        }

        if (tentativas == 5 && numeroDigitado != numeroGerado) {
            System.out.println("Você não conseguiu acertar o número em 05 tentativas. O número era: " + numeroGerado);
        }
    }
}



//TESTE DO ALURA

class tabuada {
    public static void main(String[] args) {
        Scanner leitor = new Scanner(System.in);
        System.out.println("digite o numero que vc quer a tabuada");
        int numero = leitor.nextInt();
        int resultado = 0;
        for (int i = 1; i <= 10; i++) {
            resultado = numero * i;
            System.out.println(resultado);
        }

    }
}

class Fatorial {
    public static void main(String[] args) {
        Scanner leitor = new Scanner(System.in);
        System.out.println("digite o numero que vc quer a fatorial:");
        int numero = leitor.nextInt();
        int fatorial = 1;

        for (int i = numero; i >= 1; i--) {
        fatorial = fatorial * i;
        }
        System.out.println(fatorial);
    }
}