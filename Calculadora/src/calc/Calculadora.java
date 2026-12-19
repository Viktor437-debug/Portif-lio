package calc;
import java.util.Scanner;

public class Calculadora {
	public static void main(String[] args) {
		
		int continuar = 1;
		
		while (continuar == 1) {
		
		Scanner sc = new Scanner(System.in);
		
		double numero1;
		double numero2;
		double resultado;
		
		System.out.println("=== Calculadora ===");
		
		System.out.println("Digite o primeiro número: ");
		numero1 = sc.nextDouble();
		
		System.out.println("Digite o segundo número: ");
		numero2 = sc.nextDouble();
		
		System.out.println("\nEscolha uma operação");
		System.out.println("1 - Soma");
		System.out.println("2 - Subtração");
		System.out.println("3 - Multiplicação");
		System.out.println("4 - Divisão");
		
		int operacao = sc.nextInt();
		
		switch (operacao) {
		case 1:
			resultado = numero1 + numero2;
			break;
			
		case 2:
			resultado = numero1 - numero2;
			break;
			
		case 3:
			resultado = numero1 * numero2;
			break;
			
		case 4:
			if (numero2 != 0) {
				resultado = numero1 / numero2;
			} else {
				System.out.println("Não é possível dividir por zero!");
				sc.close();
				return;
			}
			break;
			
		default:
			System.out.println("Operação inválida!");
			sc.close();
			return;
			
			
			
	
			
		} // fim do switch operação
		System.out.println("Resultado: " + resultado);
		}// fim do método while
	
	} // fim do método main
}// fim da classe Calculadora
