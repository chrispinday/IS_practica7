/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package unavarra.is.practica7.ejercicios;

import java.time.LocalDate;

/**
 *
 * @author alumno
 */
public class Paciente {
    private String nombre;
    private int anioNacimiento;
    private float peso;
    private float altura;
    
    public Paciente(String nombre, int anioNacimiento, float peso, float altura) {
        this.nombre = nombre;
        this.anioNacimiento = anioNacimiento;
        this.peso = peso;
        this.altura = altura;
    }
    
    private int obtenerEdad() {
        return LocalDate.now().getYear() - anioNacimiento;
    }
    
    private float calcularIMC() {
        return (float) ((double)peso/Math.pow((double)altura,2));
    }
    
    public boolean tieneRiesgoCardiovascular() {
        return calcularIMC() >= 25.00f && obtenerEdad() > 65;
    }
    
    public String obtenerNombre() {
        return this.nombre;
    }
}
