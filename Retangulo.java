import java.util.Scanner; 

public class Retangulo {
    public static void main(String[] args) throws Exception {
        var scanner = new Scanner(System.in);

        System.out.print("Digite a base do retângulo: ");
        var base = scanner.nextInt(); 

        System.out.print("Digite a altura do retângulo: ");
        var altura = scanner.nextInt();

        var area = base * altura;
        System.out.printf("A área do retângulo é: %d\n", area);
        scanner.close(); 
    }
}
