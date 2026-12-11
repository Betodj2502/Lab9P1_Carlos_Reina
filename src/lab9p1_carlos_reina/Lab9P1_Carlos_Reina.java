/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package lab9p1_carlos_reina;

import java.util.Scanner;
import java.util.Random;

/**
 *
 * @author betob
 */
public class Lab9P1_Carlos_Reina {

    static Scanner leer = new Scanner(System.in);
    static Random random = new Random();

    static int comparaciones;
    static int intercambio;

    public static void main(String[] args) {

        int opc = 0;

        while (opc != 4) {

            System.out.println("\nMENU PRINCIPAL");
            System.out.println("1. Crazy Boxes");
            System.out.println("2. La Bodega del Terror");
            System.out.println("3. Digito Verifcador");
            System.out.println("4. Salir");
            System.out.println("Ingrese una Opcion: ");

            opc = leer.nextInt();

            switch (opc) {
                case 1:
                    crazyBoxes();
                    break;
                case 2:
                    bodegaTerror();
                    break;
                case 3:
                    digitoVerificador();
                    break;
                case 4:
                    System.out.println("Programa Finalizado");
                    break;
                default:
                    System.out.println("Opcion Invalida");

            }
        }
    }

    public static String generarCodigo() {
        String caracteres = "ABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789";
        String codigo = "";

        for (int i = 0; i < 4; i++) {
            int posicion = random.nextInt(caracteres.length());
            codigo += caracteres.charAt(posicion);
        }
        return codigo;
    }

    public static boolean validarCodigo(String codigo) {

        if (codigo.length() != 4) {
            return false;
        }
        for (int i = 0; i < codigo.length(); i++) {
            char c = codigo.charAt(i);

            if (!(c >= 'A' && c <= 'Z')
                    && !(c >= '0' && c <= '9')) {
                return false;
            }
        }
        return true;
    }

    public static int calcularPeso(String codigo) {

        int peso = 0;

        for (int i = 0; i < codigo.length(); i++) {
            char c = codigo.charAt(i);

            if (c >= '0' && c <= '9') {
                peso += c - '0';
            }

            if (c >= 'A' && c <= 'Z') {
                peso += c - '0';
            }
        }

        return peso;
    }

    public static boolean mayor(String a, String b) {

        int pesoA = calcularPeso(a);
        int pesoB = calcularPeso(b);
        if (pesoA > pesoB) {
            return true;
        }
        if (pesoA == pesoB) {
            if (a.compareTo(b) > 0) {
                return true;
            }
        }

        return false;
    }

    public static void mostrarArreglo(String[] arreglo) {
        for (int i = 0; i < arreglo.length; i++) {

            System.out.println(arreglo[i] + "("
                    + calcularPeso(arreglo[i]) + ")");
        }
        System.out.println();
    }

    public static String[] copiarArreglo(String[] original) {

        String[] copia = new String[original.length];

        for (int i = 0; i < original.length; i++) {
            copia[i] = original[i];
        }
        return copia;
    }

        public static void bubbleSort(String[] arreglo) {

        comparaciones = 0;

        intercambio = 0;

        for (int i = 0; i < arreglo.length - 1; i++) {

            for (int j = 0; j < arreglo.length - 1 - i; j++) {

                comparaciones++;

                if (mayor(arreglo[j], arreglo[j + 1])) {

                    String temp = arreglo[j];

                    arreglo[j] = arreglo[j + 1];

                    arreglo[j + 1] = temp;

                    intercambio++;

                }
            }
        }

    }

    public static void selectionSort(String[] arreglo) {

        comparaciones = 0;
        intercambio = 0;

        for (int i = 0; i < arreglo.length - 1; i++) {
            int menor = i;

            for (int j = i + 1; j < arreglo.length; j++) {
                comparaciones++;

                if (mayor(arreglo[menor], arreglo[j])) {
                    menor = j;
                }
            }
            if (menor != i) {
                String temp = arreglo[i];

                arreglo[i] = arreglo[menor];
                arreglo[menor] = temp;

                intercambio++;
            }
        }
    }

    public static void mostrarContadores() {
        System.out.println("Comparaciones:" + comparaciones
                + " | Intercambios: " + intercambio);
    }

    public static void buscarArreglo(Srting[] arreglo) {
        System.out.println("Ingrese codigo a buscar: ");

        String codigo = leer.next().toUpperCase();

        if (!validarCodigo(codigo)) {
            System.out.println("Codigo Invalido");
            return;
        }
        int contador = 0;

        for (int i = 0; i < arreglo.length; i++) {
            contador++;
            if (arreglo[i].equals(codigo)) {
                System.out.println("Encontrado en la posicion"
                        + i + ". Comparaciones: " + contador);

                return;
            }
        }
        System.out.println("El codigo no existe.");
        System.out.println("Comparaciones: " + contador);
    }

    public static void crazyBoxes() {

        String[] original = new String[10];

        for (int i = 0; i < original.length; i++) {

            String codigo = generarCodigo();

            while (!validarCodigo(codigo)) {

                codigo = generarCodigo();

            }

            original[i] = codigo;

        }

        String[] ordenado = copiarArreglo(original);

        boolean seOrdeno = false;

        System.out.println("\nEjercicio 1 - Crazy Boxes");

        System.out.println("Codigos originales:");

        mostrarArreglo(original);

        int opc = 0;

        while (opc != 4) {

            System.out.println("\n1. Bubble Sort");

            System.out.println("2. Selection Sort");

            System.out.println("3. Busqueda lineal");

            System.out.println("4. Volver");

            System.out.println("Ingrese una opcion:");

            opc = leer.nextInt();

            switch (opc) {

                case 1:

                    ordenado = copiarArreglo(original);

                    bubbleSort(ordenado);

                    System.out.println("Arreglo ordenado:");

                    mostrarArreglo(ordenado);

                    mostrarContadores();

                    seOrdeno = true;

                    break;

                case 2:

                    ordenado = copiarArreglo(original);

                    selectionSort(ordenado);

                    System.out.println("Arreglo ordenado:");

                    mostrarArreglo(ordenado);

                    mostrarContadores();

                    seOrdeno = true;

                    break;

                case 3:

                    if (seOrdeno) {

                        buscarArreglo(ordenado);

                    } else {

                        System.out.println("Primero debe ordenar el arreglo");

                    }

                    break;

                case 4:

                    break;

                default:

                    System.out.println("Opcion invalida");

            }

        }

    }

    public static void mostrarBodega(String[][] bodega) {

        for (int i = 0; i < bodega.length; i++) {

            for (int j = 0; j < bodega[i].length; j++) {

                System.out.print(bodega[i][j] + "("
                        + calcularPeso(bodega[i][j]) + ")\t");

            }

            System.out.println();

        }

    }

    public static String[][] copiarBodega(String[][] original) {

        String[][] copia = new String[4][5];

        for (int i = 0; i < 4; i++) {

            for (int j = 0; j < 5; j++) {

                copia[i][j] = original[i][j];

            }

        }

        return copia;

    }

    public static void ordenarEstantes(String[][] bodega) {

        comparaciones = 0;

        intercambio = 0;

        for (int fila = 0; fila < 4; fila++) {

            for (int i = 0; i < 4; i++) {

                for (int j = 0; j < 4 - i; j++) {

                    comparaciones++;

                    if (mayor(bodega[fila][j],
                            bodega[fila][j + 1])) {

                        String temp = bodega[fila][j];

                        bodega[fila][j] = bodega[fila][j + 1];

                        bodega[fila][j + 1] = temp;

                        intercambio++;

                    }

                }

            }

        }

    }

   
    public static void ordenarBodegaCompleta(String[][] bodega) {

        String[] arreglo = new String[20];

        int posicion = 0;

        for (int i = 0; i < 4; i++) {

            for (int j = 0; j < 5; j++) {

                arreglo[posicion] = bodega[i][j];

                posicion++;

            }

        }

        selectionSort(arreglo);

        posicion = 0;

        for (int i = 0; i < 4; i++) {

            for (int j = 0; j < 5; j++) {

                bodega[i][j] = arreglo[posicion];

                posicion++;

            }

        }

    }

    public static void buscarBodega(String[][] bodega) {

        System.out.println("Ingrese el codigo a buscar:");

        String codigo = leer.next().toUpperCase();

        if (!validarCodigo(codigo)) {

            System.out.println("Codigo invalido");

            return;

        }

        int contador = 0;

        for (int i = 0; i < 4; i++) {

            for (int j = 0; j < 5; j++) {

                contador++;

                if (bodega[i][j].equals(codigo)) {

                    System.out.println("Encontrado en ["
                            + i + "][" + j + "]. Comparaciones: "
                            + contador);

                    return;

                }

            }

        }

        System.out.println("El codigo no existe.");

        System.out.println("Comparaciones: " + contador);

    }

    public static void bodegaTerror() {

        String[][] original = new String[4][5];

        for (int i = 0; i < 4; i++) {

            for (int j = 0; j < 5; j++) {

                String codigo = generarCodigo();

                while (!validarCodigo(codigo)) {

                    codigo = generarCodigo();

                }

                original[i][j] = codigo;

            }

        }

        String[][] bodega = copiarBodega(original);

        System.out.println("\nEjercicio 2 - Bodega del Terror");

        System.out.println("Bodega original:");

        mostrarBodega(bodega);

        int opc = 0;

        while (opc != 5) {

            System.out.println("\n1. Ordenar por estante");

            System.out.println("2. Ordenar bodega completa");

            System.out.println("3. Busqueda lineal");

            System.out.println("4. Restaurar bodega original");

            System.out.println("5. Volver");

            System.out.println("Ingrese una opcion:");

            opc = leer.nextInt();

            switch (opc) {

                case 1:

                    ordenarEstantes(bodega);

                    mostrarBodega(bodega);

                    mostrarContadores();

                    break;

                case 2:

                    ordenarBodegaCompleta(bodega);

                    mostrarBodega(bodega);

                    mostrarContadores();

                    break;

                case 3:

                    buscarBodega(bodega);

                    break;

                case 4:

                    bodega = copiarBodega(original);

                    System.out.println("Bodega restaurada:");

                    mostrarBodega(bodega);

                    break;

                case 5:

                    break;

                default:

                    System.out.println("Opcion invalida");

            }

        }

    }

    public static int sumaDirecta(int n) {

        if (n == 0) {

            return 0;

        }

        return n % 10 + sumaDirecta(n / 10);

    }

    public static int raizDigital(int n) {

        if (n < 10) {

            return n;

        }

        return sumarDigitos(n);

    }

    public static int sumarDigitos(int n) {

        int suma = sumaDirecta(n);

        System.out.print(" -> " + suma);

        return verificar(suma);

    }

    public static int verificar(int suma) {

        if (suma < 10) {

            return suma;

        }

        return raizDigital(suma);

    }

    public static void digitoVerificador() {

        String[] codigos = {
            "A7K3", "ZZZV", "B2C4", "M9X1", "Q5W8",
            "H3J7", "T0P6", "Z9Z9", "D4F2", "K8L5"

        };

        System.out.println("\nEjercicio 3 - Digito Verificador");

        for (int i = 0; i < codigos.length; i++) {

            int peso = calcularPeso(codigos[i]);

            System.out.print("Codigo: " + codigos[i]);

            System.out.print(" | Peso: " + peso);

            System.out.print(" | Traza: " + peso);

            int digito = raizDigital(peso);

            System.out.println(" | Digito verificador: " + digito);

        }

    }

}
