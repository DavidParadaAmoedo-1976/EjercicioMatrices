package org.DavidParada;

import java.util.Random;
import java.util.Scanner;

public class Matrices {
    private static Scanner sc = new Scanner(System.in);
    private static Random rand = new Random();

    public static void realizarMatriz() {
        System.out.print("Introduce el número de columnas: ");
        int columnas = Integer.parseInt(solicitarEntrada());
        System.out.print("Introduce el número de columnas: ");
        int filas = Integer.parseInt(solicitarEntrada());
        System.out.print("Introduce el entero mínimo para introducir en la matriz: ");
        int valorMin = Integer.parseInt(solicitarEntrada());
        System.out.print("Introduce el entero máximo para introducir en la matriz: ");
        int valorMax = Integer.parseInt(solicitarEntrada());
        System.out.print("introduce el rango en valor entero: ");
        int rango = Integer.parseInt(solicitarEntrada());
        System.out.println();
        System.out.println();


        Double[][] matriz = new Double[filas][columnas];

        int valorAlto;
        int valorBajo;
        for (int i = 0; i < filas; i++) {
            for (int j = 0; j < columnas; j++) {
                if (matriz[i][j] != null) {
                    double media = calcularMedia(matriz, i, j);
                    int nuevoRango = rango * (int) (media);
                    valorAlto = (int) (matriz[i][j] + nuevoRango);
                    valorBajo = (int) (matriz[i][j] - nuevoRango);
                    double numero = generarNumero(valorAlto, valorBajo);
                    double numeroFinal = 0;
                    if (numero > valorMin && numero < valorMax) {
                        numeroFinal = numero;
                    } else {
                        if (numero < valorMin) {
                            numeroFinal = valorMin;
                        }
                        if (numero > valorMax) {
                            numeroFinal = valorMax;
                        }
                    }
                    matriz[i][j] = numeroFinal / 10;
                }
                matriz[i][j] = generarNumero(valorMax, valorMin);
            }
        }
        int multi = matriz[0][0].toString().length();
        System.out.println("\t\t" + "_".repeat(multi * columnas) + "___".repeat(columnas));
        for (int i = 0; i < matriz.length; i++) {
             System.out.print("\t\t|");
            for (int j = 0; j < matriz[i].length; j++) {
                System.out.print(matriz[i][j] + " | ");
            }
            System.out.println();
        }
        System.out.println("\t\t" + "_".repeat(multi * columnas) + "___".repeat(columnas));
    }

    private static double calcularMedia(Double[][] matriz, int fila, int columna) {
        double suma = 0;
        int contador = 0;

        for (int i = fila - 1; i <= fila + 1; i++) {            // Fila superior a la casilla hasta la fila siguiente
            for (int j = columna - 1; j <= columna + 1; j++) {  // Columna anterior a la casilla hasta la columna siguiente
                if (i == fila && j == columna) {                // Evita contar la casilla anterior a la de introducir el número
                    continue;
                }

                if (i >= 0 && i < matriz.length &&           // dentro de los limites de la fila
                        j >= 0 && j < matriz[i].length) {    // dentro de los limites de la columna

                    // Comprueba valor nulo
                    if (matriz[i][j] != null) {
                        suma += matriz[i][j]; // suma la cifra al valor de la suma
                        contador++;
                    }
                }
            }
        }

        // Si no hay casillas a sumar evita division por 0, pasa en la primera casilla
        if (contador == 0) {
            return 0;
        }
        return Math.round((suma / contador) * 10.0) / 10.0;
    }

    private static double generarNumero(int valorMax, int valorMin) {
        return rand.nextInt((valorMax - valorMin) + 1) + valorMin;
    }

    private static String solicitarEntrada() {
        return sc.nextLine();
    }


}
