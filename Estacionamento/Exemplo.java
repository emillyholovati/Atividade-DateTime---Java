package Estacionamento;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.Scanner;
import java.time.Duration;

public class Exemplo {
    public static void main(String[] args) {
    Scanner scanner = new Scanner(System.in);
    // 1. Definimos o formato esperado (ex: 08:30)
    DateTimeFormatter formato = DateTimeFormatter.ofPattern("HH:mm");

    System.out.println("Placa: ");
    String placa = scanner.nextLine();

    System.out.print("Digite a hora de entrada: ");
    String entradaStr = scanner.nextLine();
    
    System.out.print("Digite a hora de saida: ");
    String saidaStr = scanner.nextLine();
    // 2. Convertemos o texto para objetos LocalTime
    LocalTime entrada = LocalTime.parse(entradaStr, formato);
    LocalTime saida = LocalTime.parse(saidaStr, formato);
    Duration diferenca = Duration.between(entrada, saida);
    
    long horas = diferenca.toHours();
    long minutos = diferenca.toMinutesPart();
    int segundos = diferenca.toSecondsPart();
    
    System.out.println("Diferenca: " + horas + " hora " + minutos + " minutos e " + segundos + " segundos");
    System.out.println("-----------------------------");
    System.out.println("Recibo");
    System.out.println("-----------------------------");
    System.out.println("Placa:" + placa);
    System.out.println("Entrada: " + entrada);
    System.out.println("Saida: " + saida);
    System.out.println("Tempo total (em minutos): ");
    System.out.println("Total a pagar: ");
    System.out.println("-----------------------------");
    
    scanner.close();
        
    }
}
