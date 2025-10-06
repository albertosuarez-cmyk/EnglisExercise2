package englishexercises;

import java.util.Scanner;

public class Exercise03 {

	public static void main(String[] args) {
		
		//Creamos el escaner
		
		Scanner sc = new Scanner (System.in);
		
		//Creamos las variables
		
		double longitud;
		double altura;
		double area;
		double perimetro;
		
		//Preguntamos los valores
		
		System.out.println("¿Cual es la longitd del rectangulo?");
		longitud = sc.nextDouble();
		
		System.out.println("Cual es la altura del rectangulo?");
		altura = sc.nextDouble();
		
		//Caculamos el Area y el perimetro
		
		area = (longitud * altura);
		perimetro = 2 * (longitud + altura);
		
		//Mostramos los resultados
		
		System.out.println("El area del rectangulo es " + area + ". El perimetro del rectangulo es " + perimetro);
		
	}

}
