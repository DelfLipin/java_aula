package aulaJava;

import java.util.Scanner;

public class estrutura_teste {
	
	
	public static void main(String args[]) {
		
		Scanner entrada = new Scanner(System.in);
		estruturaCondicional objeto = new estruturaCondicional();
		objeto.avaliarIdade();
		System.out.println("***Processando segundo Metodo***");
		
		System.out.print("Digite a nota: ");
		int nota = entrada.nextInt();
		String resultado = objeto.verificarNota(nota);
		System.out.println("Qual a menção: "+resultado);
		System.out.println("***Processando Terceiro Metodo***");
		
		System.out.print("Digite o Primeiro valor: ");
		double v1 = entrada.nextDouble();
		System.out.print("Digite o segundo valor: ");
		double v2 = entrada.nextDouble();
		System.out.print("Digite o operador: ");
		char op = entrada.next().charAt(0);
		
		double calculo = objeto.calcular(v1, v2, op);
		System.out.println("Resultado é: "+calculo);
		
	}//fim do main
}//fim da classe 

