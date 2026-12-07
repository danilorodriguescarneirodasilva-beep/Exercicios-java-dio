import java.util.Scanner;

public class DiferencaIdade {
    public static void main(String[] args) throws Exception {
        var scanner = new Scanner(System.in);

        System.out.print("Digite a idade da primeira pessoa: ");
        var idade1 = scanner.nextInt();

        scanner.nextLine(); // Consume the newline character

        System.out.print ("Digite o nome da primeira pessoa: ");
        var nome1 = scanner.nextLine();

        System.out.print("Digite a idade da segunda pessoa: ");
        var idade2 = scanner.nextInt();

        scanner.nextLine(); // Consume the newline character

        System.out.print ("Digite o nome da segunda pessoa: ");
        var nome2 = scanner.nextLine();

        var diferenca = Math.abs(idade1 - idade2);

        System.out.printf("A diferença de idade entre %s e %s é %d anos\n", nome1, nome2, diferenca);
        scanner.close();
    }
}
