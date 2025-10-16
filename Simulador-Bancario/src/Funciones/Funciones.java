package Funciones;

import java.io.*;

public class Funciones {

    private double leerSaldo() {
        
        try (DataInputStream in = new DataInputStream(new FileInputStream("saldo.dat"))) {
            return in.readDouble();
        } catch (FileNotFoundException e) {
            return 0.0;
        } catch (IOException e) {
            System.err.println("Error al leer el archivo de saldo: " + e.getMessage());
            return 0.0;
        }
    }
    
    private void escribirSaldo(double saldo) {

        try (DataOutputStream out = new DataOutputStream(new FileOutputStream("saldo.dat"))) {
            out.writeDouble(saldo);
            if (saldo == 0){
                out.writeDouble(0.0);
            }
        } catch (IOException e) {
            System.err.println("Error al escribir el archivo de saldo: " + e.getMessage());
        }
    }

    public void Depositar(double deposito) {
        double saldoActual = leerSaldo();
        double saldoFinal = saldoActual + deposito;
        escribirSaldo(saldoFinal);
    }

    public void Retirar(double retiro) {
        double saldoActual = leerSaldo();

        if (retiro <= saldoActual) {
            double saldoFinal = saldoActual - retiro;
            escribirSaldo(saldoFinal);
        } else {
            System.out.println("Saldo insuficiente. Saldo actual: " + saldoActual);
        }
    }

    public Double Mostrar() {
        return leerSaldo();
    }
}
