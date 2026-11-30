package SJF;

import java.util.Scanner;

public class Main {
    public static void main(String[] args){
        // Pedimos el número de procesos
        int n;
        Scanner scn = new Scanner(System.in);

        System.out.println("Introduzca el número de procesos");
        n = scn.nextInt();

        // Creamos arrays
        int [] llegada = new int [n];
        int [] rafaga = new int [n];
        int [] finalizacion = new int [n];
        int [] retorno = new int [n];
        int [] espera = new int [n];
        boolean [] completado = new boolean [n]; // para marcar procesos terminados

        // Entrada de datos.Pedimos al usuario los valores de ráfaga y llegada de nuestra tabla
        for(int i = 0; i < n; i++){
            System.out.println("\nProceso " + (i+1)+":"); // Imprimimos los nombres de los procesos (n=3 --> 3 procesos creados)

            System.out.println("Tiempo de llegada:"); // Imprimimos los enunciados de los Tiempos de llegada de cada proceso
            llegada[i]=scn.nextInt(); // Habilitamos la escritura para colocar el tiempo de llegada que queremos para cada proceso

            System.out.println("Tiempo de ráfaga:"); // Imprimimos los enunciados de los Tiempos de ráfaga de cada proceso
            rafaga[i]=scn.nextInt(); // Habilitamos la escritura para colocar el tiempo de ráfaga que queremos para cada proceso

        }



    }

}
