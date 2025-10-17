/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package simulador.bancario;

import java.util.Scanner;

import Funciones.Funciones;

/**
 *
 * @author cdavi
 */
public class SimuladorBancario {

    /**
     * @param args the command line arguments
     */
    public static Scanner input = new Scanner(System.in);
    public static int opcionMenu = 0;

    public static void menu() {
        System.out.println("---     SISTEMA BANCARIO     ---");
        System.out.println("1. Depositar");
        System.out.println("2. Retirar");
        System.out.println("3. Mostrar Saldo");
        System.out.println("4. Ver Historial");
        System.out.println("5. Salir");
        System.out.print("Seleccione una opcion del menu: ");
        opcionMenu = input.nextInt();
    }

    public static void main(String[] args) {

        // Menu form = new Menu();
        Funciones function = new Funciones();
        double saldo = 0;


        do {
        menu();

        switch (opcionMenu) {
        case 1:
            do{
                System.out.print("Digite la cantidad a depositar: ");
                saldo = input.nextDouble();
            }while(saldo < 0);
            
            function.Depositar(saldo);
            break;
        case 2:
            do{
                System.out.print("Digite la cantidad a retirar: ");
                saldo = input.nextDouble();
            }while(saldo < 0);

            function.Retirar(saldo);
            break;
        case 3:
            System.out.println(String.format("Su saldo total es de $%.2f",
            function.Mostrar()));
            break;
        case 4:
            function.VerHistorial();
            break;

        default:
        break;
        }
        } while (opcionMenu > 0 & opcionMenu < 5);

        // form.setVisible(true);
    }

}
