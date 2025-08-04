package org.example;


import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        String verde="\u001B[32m";
        String rojo="\u001B[31m";
        String amarillo="\u001B[33m";
        String azul="\u001B[34m";
        String purpura="\u001B[35m";
        String negro="\u001B[30m ";

        System.out.println(verde+ "*** FABRICA DE LICORES DE ANTIOQUIA\uD83E\uDD43 ***");
        System.out.println(azul+"***********************************************");

        Scanner leerDato = new Scanner(System.in);

        System.out.println("Bienvenido: ");
        System.out.println("Ingresa tu usuario\uD83D\uDE0E : ");
        String nombreUsuario=leerDato.nextLine();

        System.out.println("Ingresa tu contraseña\uD83D\uDD11 : ");
        String contraseñaUsuario=leerDato.nextLine();

        System.out.println(purpura+"El usuario ingresado fue: "+nombreUsuario);
        System.out.println("La contraseña ingresada fue: "+contraseñaUsuario);


    }
}