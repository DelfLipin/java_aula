package aulaJava;

import java.util.Scanner;

public class estruturaCondicional {
    public void avaliarIdade(){
        Scanner input = new Scanner(System.in);

        System.out.println("Digite o idade: ");
        int idade = input.nextInt();
        if (idade >= 18){
            System.out.println("Maior de idade: " + idade);
        } else {
            System.out.println("Menor de idade: " + idade);
        }
    }

    public String verificarNota(int nota){
        if (nota >= 90){
            return "Nota A";
        } else if (nota >= 80){
            return "Nota B";
        } else if (nota >= 70){
            return "Nota C";
        } else {
            return "Nota D";
        }
    }


// fim metodo calcular nota 

public double calcular(double num1, double num2,char operador) {
	double resultado=0.0;
	switch (operador)
	{
	case '=' :
		resultado = num1 + num2;
	break;
	case '-':
		break;
	case '/':
		if(num2 != 0) {
			resultado= num1 / num2;
		}
		else {
			System.out.println("Não se pode dividir por zero!");
		}
	
	} //fim do switch
	return resultado;
}// fim do metodo calcular
}