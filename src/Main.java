import java.util.Scanner;

public class Main {
    private static final Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {

        
        int option;
        FormaGeometrica formaGeometrica = null;

        while (true) {
            System.out.println("Escolha uma opção");
            System.out.println("1 - Calcular quadrado");
            System.out.println("2 - Calcular retangulo");
            System.out.println("3 - Calcular Circulo");
            System.out.println("4 - Sair");
            option = sc.nextInt();

            if (option == 1) {
                formaGeometrica = formquadrado();

            } else if (option == 2) {
                formaGeometrica = formRetangular();

            } else if (option == 3) {
                formaGeometrica = formCircle();

            } else if (option == 4) {
                break;
            } else {
                System.out.println("Valor invalido!");
            }
            System.out.println("O resutado do calculo " + formaGeometrica.getArea());

        }

    }

    private static FormaGeometrica formquadrado() {
        System.out.println("Informe o valor do lado do quadrado");
        var lado = sc.nextDouble();
        return new Quadrado(lado);
    }

    private static FormaGeometrica formRetangular() {
        System.out.println("Informe o valor da base do retangugo");
        double base = sc.nextDouble();

        System.out.println("Informe o valor da altura do retangugo");
        double altura = sc.nextDouble();

        return new Retangulo(base, altura);
    }

    private static FormaGeometrica formCircle() {
        System.out.println("Informe o raio do circulo");
        var raio = sc.nextDouble();
        return new Circulo(raio);
    }
}