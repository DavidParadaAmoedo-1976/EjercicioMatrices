package org.DavidParada;

import java.util.Random;
import java.util.Scanner;

public class Matrices2 {

    private static Scanner sc = new Scanner(System.in);
    private static Random rand = new Random();

    public static void realizarMatriz() {

        System.out.print("Introduce el número de columnas: ");
        int columnas = Integer.parseInt(solicitarEntrada());

        System.out.print("Introduce el número de filas: ");
        int filas = Integer.parseInt(solicitarEntrada());

        System.out.print("Introduce el valor mínimo: ");
        int valorMin = Integer.parseInt(solicitarEntrada());

        System.out.print("Introduce el valor máximo: ");
        int valorMax = Integer.parseInt(solicitarEntrada());

        System.out.print("Introduce el rango: ");
        int rango = Integer.parseInt(solicitarEntrada());

        Double[][] matriz = new Double[filas][columnas];

        // 🔹 1. Rellenar matriz con decimales
        for (int i = 0; i < filas; i++) {
            for (int j = 0; j < columnas; j++) {
                matriz[i][j] = generarNumero(valorMin, valorMax);
            }
        }

        // 🔹 2. Aplicar lógica con media
        for (int i = 0; i < filas; i++) {
            for (int j = 0; j < columnas; j++) {

                double media = calcularMedia(matriz, i, j);

                double valorBajo = media - rango;
                double valorAlto = media + rango;

                double numero = generarNumero(valorBajo, valorAlto);

                // Limitar al rango global
                if (numero < valorMin) numero = valorMin;
                if (numero > valorMax) numero = valorMax;

                matriz[i][j] = redondear1Decimal(numero);
            }
        }

        // 🔹 3. Mostrar matriz
        imprimirMatriz(matriz);
    }

    // 🔹 Genera números con decimales reales
    private static double generarNumero(double min, double max) {
        return min + (max - min) * rand.nextDouble();
    }

    // 🔹 Calcula media de vecinos
    private static double calcularMedia(Double[][] matriz, int fila, int columna) {
        double suma = 0;
        int contador = 0;

        for (int i = fila - 1; i <= fila + 1; i++) {
            for (int j = columna - 1; j <= columna + 1; j++) {

                if (i == fila && j == columna) continue;

                if (i >= 0 && i < matriz.length &&
                        j >= 0 && j < matriz[i].length) {

                    if (matriz[i][j] != null) {
                        suma += matriz[i][j];
                        contador++;
                    }
                }
            }
        }

        if (contador == 0) return 0;

        return redondear1Decimal(suma / contador);
    }

    // 🔹 Redondear a 1 decimal
    private static double redondear1Decimal(double numero) {
        return Math.round(numero * 10.0) / 10.0;
    }

    // 🔹 Mostrar matriz bonita
    private static void imprimirMatriz(Double[][] matriz) {
        for (int i = 0; i < matriz.length; i++) {
            System.out.print("\t| ");
            for (int j = 0; j < matriz[i].length; j++) {
                System.out.print(String.format("%.1f", matriz[i][j]) + " | ");
            }
            System.out.println();
        }
    }

    private static String solicitarEntrada() {
        return sc.nextLine();
    }
}
