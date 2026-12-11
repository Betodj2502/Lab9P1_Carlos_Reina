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
        
        for(int i = 0; i < 4; i++) {
            int posicion = random.nextInt(caracteres.length());
            codigo += caracteres.charAt(posicion);
        }
        return codigo;
    }
    
    public static boolean validarCodigo(String codigo) {
        
        if (codigo.length() != 4) {
            return false;
        }
        for ( int i = 0; i < codigo.length(); i++) {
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
        
        for(int i = 0; i < codigo.length(); i++) {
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
    
    public static  
}
