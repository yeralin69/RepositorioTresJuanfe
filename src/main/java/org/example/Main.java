package org.example;


import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        String Verde="\u001B[32m";
        String rojo="\u001B[31m";
        String amarillo="\u001B[33m";
        String azul="\u001B[34m";
        String purpura="\u001B[35m";
        String negro="\u001B[30m";

        System.out.println(Verde+"**** FABRICA DE LICORES ANTIOQUIA\uD83C\uDF7E****");
        System.out.println("***************************");
        Scanner leerDato=new Scanner(System.in);

        System.out.println("bienvenido");
        System.out.println("ingresa tu usuario\uD83D\uDC69");
        String nombreUsuario=leerDato.nextLine();

        System.out.println("ingresa tu contraseña\uD83D\uDC47");
        String contraseñaUsuario=leerDato.nextLine();

        System.out.println(purpura+"el usuario ingresado fue"+nombreUsuario);
        System.out.println("la contraseña ingresada fue"+contraseñaUsuario);


        }
    }
