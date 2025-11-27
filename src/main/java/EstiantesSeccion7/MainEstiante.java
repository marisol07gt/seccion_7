/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package EstiantesSeccion7;

/**
 *
 * @author M. Tovar
 */
public class MainEstiante {
  
    public static void main(String[] args) {
        // Crear tres instancias
        Estudiante mary = new Estudiante("Mary Jones", 14, 46);
        Estudiante john = new Estudiante("John Stiner", 60, 173);
        Estudiante ari = new Estudiante("Ari Samala", 31, 69);
        
        // Mostrar información inicial
        System.out.println("Estudiante: " + ari.getNombre() + 
                          ", Créditos: " + ari.getCreditos() + 
                          ", GPA: " + ari.getGPA());
        
        // Agregar 13 créditos y 52 puntos de calidad a Ari
        ari.actualizarCreditos(13, 52);
        
        // Mostrar información actualizada
        System.out.println("Después de actualizar:");
        System.out.println("Estudiante: " + ari.getNombre() + 
                          ", Créditos: " + ari.getCreditos() + 
                          ", GPA: " + ari.getGPA());
    }
}
    

