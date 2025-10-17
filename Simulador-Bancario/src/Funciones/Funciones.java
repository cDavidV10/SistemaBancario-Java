package Funciones;

import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.file.Files;
import java.nio.file.NoSuchFileException;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardOpenOption;

public class Funciones {

    private final Path archivo = Paths.get("saldo.dat");

    private double leerSaldo() {

        try {
            byte [] bytes = Files.readAllBytes(archivo);

            if(bytes.length == 0){
                return 0.0;
            }

            ByteBuffer buffer = ByteBuffer .wrap(bytes);
            return buffer.getDouble();
        } catch (NoSuchFileException e) {
            return 0.0;
        } catch (IOException e) {
            System.err.println("Error al leer el archivo de saldo: " + e.getMessage());
            return 0.0;
        }
    }
    
    private void escribirSaldo(double saldo) {

        try {
            ByteBuffer buffer = ByteBuffer.allocate(Double.BYTES);
            buffer.putDouble(saldo);

            Files.write(archivo, buffer.array(), StandardOpenOption.CREATE, StandardOpenOption.TRUNCATE_EXISTING);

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
