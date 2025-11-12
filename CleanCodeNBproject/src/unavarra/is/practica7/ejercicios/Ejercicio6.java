package unavarra.is.practica7.ejercicios;

public class Ejercicio6 {
    
    public static char DNI(int dni){
        String letras = "TRWAGMYFPDXBNJZSQVHLCKE";
        return letras.charAt(dni%23);
        
    }


    public static void main(String[] args) {
        System.out.println(DNI(72700123)); 
    }
    
}
