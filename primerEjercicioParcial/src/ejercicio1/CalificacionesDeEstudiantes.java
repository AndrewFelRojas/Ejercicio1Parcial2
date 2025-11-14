package ejercicio1;

import java.util.Scanner;

/**
 * Programa que gestiona las calificaciones de estudiantes en matrices.
 * donde se pueden ingresar nombres y notas, calcular promedios,
 * identificar al estudiante con mejor promedio y mostrar resultados finales.
 * para el primer ejercicio del parcial 2 de programacion 1.
 * @author andres
 * @version 1.0
 * @since 2025
 * 
 */
class CalificacionesDeEstudiantes {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		double[][] notas=null;
		String[] estudiantes=null;
		int opcion;
		 do {
			 System.out.println("\n=== SISTEMA DE CALIFICACIONES DE ESTUDIANTES ===");
			 System.out.println("1. Ingresar nombres de estudiantes y notas");
			 System.out.println("2. Calcular promedio por estudiante");
			 System.out.println("3. Calcular promedio por evaluación");
			 System.out.println("4. Estudiante con mayor promedio");
			 System.out.println("5. resultados finales (aprobados y reprobados)");
			 System.out.println("6. Salir");
			 switch(opcion=sc.nextInt()) {
			 // Ingresar nombres de estudiantes y notas
			 case 1:
				 estudiantes=new String[5];
				 notas=new double[5][4];
				 System.out.println("=== INGRESO DE NOTAS ===");
				 for(int i=0;i<5;i++) {
					 System.out.printf("Ingrese el nombre del estudiante %d: ",i+1);
					 estudiantes[i]=sc.next();
					 for(int j=0;j<4;j++) {
						 System.out.printf("Ingrese la nota del estudiante %s en evaluación %d: ",estudiantes[i],j+1);
						 notas[i][j]=sc.nextDouble();
					 }
				 }
				 break;
				 // Calcular promedio por estudiante
				 case 2:
				 System.out.println("=== PROMEDIO POR ESTUDIANTE ===");
				 for(int i=0;i<5;i++) {
				 double suma=0;
				 	for(int j=0;j<4;j++) {
				 		suma+=notas[i][j];
				 		}
				 double promedio=suma/4;
				 					 System.out.printf("%s → %.2f\n",estudiantes[i],promedio);
				 				 }
				 break;
				 // Calcular promedio por evaluación
			     case 3:
				 System.out.println("=== PROMEDIO POR EVALUACIÓN ===");
				 for(int j=0;j<4;j++) {
					 double suma=0;
					 for(int i=0;i<5;i++) {
						 suma+=notas[i][j];
					 }
					 double promedio=suma/5;
					 System.out.printf("Evaluación %d → %.2f\n",j+1,promedio);
				 }
				 break;
				 // Estudiante con mayor promedio
			     case 4:
				System.out.println("=== MEJOR PROMEDIO ===");
				double mejorPromedio=0;
				String mejorEstudiante="";
				for(int i=0;i<5;i++) {
					double suma=0;
					for(int j=0;j<4;j++) {
						suma+=notas[i][j];
					}
					double promedio=suma/4;
					if(promedio>mejorPromedio) {
						mejorPromedio=promedio;
						mejorEstudiante=estudiantes[i];
					}
				}
				System.out.printf("La estudiante con mejor promedio es: %s (%.2f)\n",mejorEstudiante,mejorPromedio);
				break;
				// Resultados finales ( muestra aprobados y reprobados)
				  case 5:
					System.out.println("=== RESULTADOS FINALES ===");
					System.out.println("--------------------------------------------------------");
					System.out.printf("| %-11s | %-5s | %-5s | %-5s | %-5s | %-8s |\n","Estudiante","Eval1","Eval2","Eval3","Eval4","Estado");
					System.out.println("--------------------------------------------------------");
					for(int i=0;i<5;i++) {
						double suma=0;
						for(int j=0;j<4;j++) {
							suma+=notas[i][j];
						}
						double promedio=suma/4;
						String estado=promedio>=3.0?"Aprobado":"Reprobado";
						System.out.printf("| %-11s | %-5.1f | %-5.1f | %-5.1f | %-5.1f | %-8s |\n",
								estudiantes[i],notas[i][0],notas[i][1],notas[i][2],notas[i][3],estado);
					}
					System.out.println("--------------------------------------------------------");
					break;
					// Salir del sistema
				  case 6:
					  System.out.println("Saliendo del sistema...");
					  break;
				  default:
					  System.out.println("Opción no válida. Intente de nuevo.");
					  break;
			 }
	}while(opcion!=6);
	}
}
