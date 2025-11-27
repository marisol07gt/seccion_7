/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package JuegosSeccion7;
 import java.util.Scanner;
import java.util.ArrayList;
import javax.smartcardio.Card;

/**
 *
 * @author M. Tovar
 */
public class MainJuegos {
   
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ArrayList<Card> mano = new ArrayList<>();
        int totalPuntos = 0;
        
        // Generar dos cartas iniciales
        for(int i = 0; i < 2; i++) {
            Card nuevaCarta = generarCartaAleatoria();
            mano.add(nuevaCarta);
            totalPuntos += nuevaCarta.points;
            System.out.println("Carta " + (i+1) + ": " + nuevaCarta);
        }
        
        System.out.println("Puntos totales: " + totalPuntos);
        
        // Permitir al usuario pedir más cartas
        boolean continuar = true;
        while(continuar && totalPuntos < 21 && mano.size() < 5) {
            System.out.print("¿Quieres otra carta? (s/n): ");
            String respuesta = scanner.nextLine().toLowerCase();
            
            if(respuesta.equals("s")) {
                Card nuevaCarta = generarCartaAleatoria();
                mano.add(nuevaCarta);
                totalPuntos += nuevaCarta.points;
                
                System.out.println("Nueva carta: " + nuevaCarta);
                System.out.println("Puntos totales: " + totalPuntos);
                
                if(totalPuntos > 21) {
                    System.out.println("¡Te pasaste de 21! Perdiste.");
                    continuar = false;
                } else if(totalPuntos == 21) {
                    System.out.println("¡Blackjack! Ganaste.");
                    continuar = false;
                } else if(mano.size() == 5) {
                    System.out.println("Tienes 5 cartas. Tu puntaje final: " + totalPuntos);
                    continuar = false;
                }
            } else {
                continuar = false;
                System.out.println("Te plantaste con " + totalPuntos + " puntos.");
            }
        }
        
        scanner.close();
    }
    
    public static Card generarCartaAleatoria() {
        int suitNumber = (int)(Math.random() * 4.0 + 1);
        int faceNumber = (int)(Math.random() * 13.0 + 1);
        return new Card(suitNumber, faceNumber);
    }
}
    
    

