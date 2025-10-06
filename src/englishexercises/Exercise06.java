package englishexercises;

import java.util.Scanner;

public class Exercise06 {

	public static void main(String[] args) {
		
		//Create the Scanner
		
		Scanner sc = new Scanner(System.in);
		
		//Create the variables
		
		int numeroEstudiantes;
		int numeroGrupos;
		int gruposCompletos;
		int sobra;
		
		//Question the variables
		
		System.out.println("¿Cuantos estudiantes hay?");
		numeroEstudiantes = sc.nextInt();
		
		System.out.println("¿Cuantas personas pueden estar en un grupo?");
		numeroGrupos = sc.nextInt();
		
		//Calculate
		
		gruposCompletos = (numeroEstudiantes / numeroGrupos);
		sobra = (numeroEstudiantes % numeroGrupos);
		
		//Answer
		
		System.out.println("El total de grupos completos serian un total de " + gruposCompletos + " y sobrarían un total de " + sobra + " estudiantes" );
		
		
	}
}
