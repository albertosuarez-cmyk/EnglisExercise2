package englishexercises;

import java.util.Scanner;

public class Exercise02 {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		
		//Creamos las variables
		
		int edad;
		int añoActual;
		int fechaDeNacimiento;
		
		//Preguntamos la edad
		
		System.out.println("¿Cuantos años tienes?");
		edad = sc.nextInt();
		
		//Preguntamos el año actual
		
		System.out.println("¿En que año estamos?");
		añoActual = sc.nextInt();
		
		//Calculamos la fecha de nacimiento restando el año actual con la edad
		
		fechaDeNacimiento = (añoActual - edad);
		
		//Mostramos los resultados
		
		System.out.println("Si has cumplido " + edad + " años en " + añoActual + ", naciste en " + (fechaDeNacimiento) + ". Si ya tenias " + edad + " años antes de 2025, naciste en el " + (fechaDeNacimiento -1));
	}
}
