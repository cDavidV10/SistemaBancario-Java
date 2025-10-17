package Funciones;

import java.io.FileInputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.nio.ByteBuffer;
import java.nio.file.Files;
import java.nio.file.NoSuchFileException;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardOpenOption;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;



public class Funciones {

    private final Path archivo = Paths.get("saldo.dat");
    private final Path archivoHistorial = Paths.get("historial.dat");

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

    private List<HistorialBancario> leerHistorial(){
        List<HistorialBancario> registrosExistentes = new ArrayList<>();

        try (ObjectInputStream historial = new ObjectInputStream(Files.newInputStream(archivoHistorial))) {
            registrosExistentes = (List<HistorialBancario>) historial.readObject();
        } catch (IOException | ClassNotFoundException e) {
            System.err.println("Error al leer el historial: " + e.getMessage());
        }
        return registrosExistentes;
    }

    private void escribirHistorial(String accion, double monto){
        List<HistorialBancario> registros = leerHistorial();
        
        HistorialBancario registro = new HistorialBancario(accion, monto);
        
        registros.add(registro);
        
        try (ObjectOutputStream historial = new ObjectOutputStream(Files.newOutputStream(archivoHistorial, StandardOpenOption.CREATE, StandardOpenOption.TRUNCATE_EXISTING))) {
            historial.writeObject(registros);
            System.out.println("Registro de historial guardado.");
        } catch (IOException e) {
            System.err.println("Error al escribir en el historial: " + e.getMessage());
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
        escribirHistorial("Deposito", deposito);
    }

    public void Retirar(double retiro) {
        double saldoActual = leerSaldo();

        if (retiro <= saldoActual) {
            double saldoFinal = saldoActual - retiro;
            escribirSaldo(saldoFinal);
            escribirHistorial("Retiro", retiro);
        } else {
            System.out.println("Saldo insuficiente. Saldo actual: " + saldoActual);
        }
    }

    public Double Mostrar() {
        return leerSaldo();
    }

    public void VerHistorial(){
        List<HistorialBancario> historialCompleto = leerHistorial();
        
        if (historialCompleto.isEmpty()) {
            System.out.println("El historial está vacío.");
            return;
        }

        System.out.println("--- Historial de Transacciones ---");
        Collections.reverse(historialCompleto);
        
        for (HistorialBancario registro : historialCompleto) {
            System.out.println(registro);
        }
    }
}
