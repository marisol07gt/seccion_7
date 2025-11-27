/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package EstiantesSeccion7;

/**
 *
 * @author M. Tovar
 */
class Estudiante {
     private String nombre;
    private int creditos;
    private double gpa;
    private double puntosCalidad;
    
    
    public Estudiante(String nombre, int creditos, double puntosCalidad) {
        this.nombre = nombre;
        this.creditos = creditos;
        this.puntosCalidad = puntosCalidad;
        this.gpa = calcularGPA();
    }
    
   
    public double calcularGPA() {
        if (creditos == 0) return 0.0;
        return puntosCalidad / creditos;
    }
    
    public void actualizarCreditos(int nuevosCreditos, double nuevosPuntosCalidad) {
        this.creditos += nuevosCreditos;
        this.puntosCalidad += nuevosPuntosCalidad;
        this.gpa = calcularGPA();  // Recalcular GPA
    }
    
    
    public String getNombre() { return nombre; }
    public int getCreditos() { return creditos; }
    public double getGPA() { return gpa; }
    public double getPuntosCalidad() { return puntosCalidad; }
}
    


    
