public class teste {
	public static void main(String[] args) {
		java.util.Scanner scanner = new java.util.Scanner(System.in);

		System.out.print("Digite seu nome completo: ");
		String nome = scanner.nextLine();

		System.out.print("Digite seu CPF: ");
		String cpf = scanner.nextLine();

		System.out.print("Digite sua idade: ");
		int idade = scanner.nextInt();

		System.out.print("Digite seu peso em kg: ");
		double peso = scanner.nextDouble();

		System.out.print("Digite sua altura em metros (use ponto decimal): ");
		double altura = scanner.nextDouble();
		scanner.nextLine();

		System.out.print("Digite seu estado civil: ");
		String estadoCivil = scanner.nextLine();

		System.out.println("\nBem-vindo(a), " + nome + "!");
		System.out.println("\n--- Dados informados ---");
		System.out.println("Nome completo: " + nome);
		System.out.println("CPF: " + cpf);
		System.out.println("Idade: " + idade + " anos");
		System.out.printf(java.util.Locale.US, "Peso: %.2f kg%n", peso);
		System.out.printf(java.util.Locale.US, "Altura: %.2f m%n", altura);
		System.out.println("Estado civil: " + estadoCivil);

		scanner.close();
	}
}
