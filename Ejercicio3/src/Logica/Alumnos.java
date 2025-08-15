package Logica;

import java.util.Scanner;

public class Alumnos {

    public static void main(String[] args) {

        Scanner teclado = new Scanner(System.in);

        //varibles 
        double sumaMayorIgual6 = 0;
        int contadorMayorIgual6 = 0;

        double sumaMenor6 = 0;
        int contadorMenor6 = 0;

        int cantidadNotas1 = 0;

        double sumaTotal = 0;
        int contadorTotal = 0;

        //Pedir calificaciones 
        for (int i = 1; i <= 10; i++) {
            System.out.print("Ingrese la calificacion " + i + " : ");
            double nota = teclado.nextDouble();

            //condicion menor 1
            if (nota < 1) {
                System.out.println("Error, No hay calificacion menor a 1");
                return;
            }

            //contar notas igual a 1
            if (nota == 1) {
                cantidadNotas1++;

            }
            if (nota >= 6) {
                sumaMayorIgual6 += nota;
                contadorMayorIgual6++;
            } else {
                sumaMenor6 += nota;
                contadorMenor6++;
            }

            sumaTotal += nota;
            contadorTotal++;
        }

        double promedioMayoresIguales6 = 0;
        double promedioMenores6 = 0;
        double promedioTotal = 0;

        if (contadorMayorIgual6 > 0) {
            promedioMayoresIguales6 = sumaMayorIgual6 / contadorMayorIgual6;
        }
        if (contadorMenor6 > 0) {
            promedioMenores6 = sumaMenor6 / contadorMenor6;
        }
        if (contadorTotal > 0) {
            promedioTotal = sumaTotal / contadorTotal;
        }

        //consola
        System.out.println("====Resultados: =======");
        System.out.println("Promedio de notas >= 6: " + promedioMayoresIguales6);
        System.out.println("Promedio de notas < 6: " + promedioMenores6);
        System.out.println("Cantidad de notas iguales a 1: " + cantidadNotas1);
        System.out.println("Promedio total: " + promedioTotal);

    }

}
