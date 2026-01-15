public class Condicional {
    public static void main(String[] args) {
        int anoDeLancamento = 2022;
        boolean incluidoNoPLano = true;
        double notaDoFilme = 8.1;
        String tipoPlano = "plus";

        if (anoDeLancamento >= 2022) {
            System.out.println("Lancamento ");
        }
        else {
            System.out.println("um filme retrô");
        }

        if (incluidoNoPLano == true || tipoPlano.equals("plus")) {
            System.out.println("filme liberado");
        } else {
            System.out.println("deve pagar locacao");
        }
            if (incluidoNoPLano == true && tipoPlano.equals("plus")) {
                System.out.println("filme liberado");
            } else{
                System.out.println("deve pagar locacao");
        }
    }
}



/*EXERCICIOS DE CONDICIONAIS*/


/*class Numero {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Digite um numero: ");
        int numero = scanner.nextInt();

        if (numero >= 0) {
            System.out.println("Esse numero é positivo");
        }
        else {
            System.out.println("Esse numero é negativo");

            scanner.close();
        }
    }
}

class NumeroComparacao {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Digite dois numeros ");
        System.out.println("digito o primeiro numero:");
        int numero1 = scanner.nextInt();
        System.out.println("digito o segundo numero:");
        int numero2 = scanner.nextInt();

        if (numero1 > numero2) {
            System.out.println("o primeiro numero é maior que o segundo");
        } else if (numero1 < numero2) {
            System.out.println("o primeiro numero é menor que o segundo");
        } else {
            System.out.println("esses numeros sao iguais");
        }
        scanner.close();
    }
}

class AreaPoligono {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("===== MENU =====");
        System.out.println("1 - quadrado");
        System.out.println("2 - circulo");
        System.out.print("Escolha uma opção: ");

        int opcao = scanner.nextInt();

        if (opcao == 1) {
            System.out.println("insira a medida do lado do quadrado");
            int medidaQuadrado = scanner.nextInt();
            double areaQuadrado = medidaQuadrado * medidaQuadrado;
            System.out.println(areaQuadrado);
        } else if (opcao == 2) {
            System.out.println("insira a medida do lado do circulo");
            int medidaCirculo = scanner.nextInt();
            double areaCiculo =  Math.PI * medidaCirculo * medidaCirculo;
            System.out.println(areaCiculo);
        }
        scanner.close();
    }
}

class Tabuada {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Digite um número: ");
        int n = scanner.nextInt();

        System.out.println(n + " x 1 = " + (n * 1));
        System.out.println(n + " x 2 = " + (n * 2));
        System.out.println(n + " x 3 = " + (n * 3));
        System.out.println(n + " x 4 = " + (n * 4));
        System.out.println(n + " x 5 = " + (n * 5));
        System.out.println(n + " x 6 = " + (n * 6));
        System.out.println(n + " x 7 = " + (n * 7));
        System.out.println(n + " x 8 = " + (n * 8));
        System.out.println(n + " x 9 = " + (n * 9));
        System.out.println(n + " x 10 = " + (n * 10));

        scanner.close();
    }
}

class ParOuImpar {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Digite um numero: ");
        int numero = scanner.nextInt();
        if (numero % 2 == 0) {
            System.out.println("par");

        }else  {
            System.out.println("impar");
        }
        scanner.close();
    }

}
*/
