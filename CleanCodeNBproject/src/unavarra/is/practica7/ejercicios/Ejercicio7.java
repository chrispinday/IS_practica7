package unavarra.is.practica7.ejercicios;

public class Ejercicio7 {
    
    public static void procesar(String[] a){
        Paciente paciente;
        
        for (String cadena : a) {
            String[] t = cadena.split(",");  // "nombre,peso,altura,año"
            paciente = new Paciente(t[0], Integer.parseInt(t[3]), Float.parseFloat(t[1]), Float.parseFloat(t[2]));
            if (paciente.tieneRiesgoCardiovascular()) {
                System.out.println(paciente.obtenerNombre() + " tiene riesgo cardiovascular");
            }
        }
    }

    public static void main(String[] args) {  
        procesar(new String[]{
            "paciente1,80.2,1.84,2001",
            "paciente2,90.2,1.75,1940",
            "paciente3,89.2,1.75,2001"
        });
    }
    
}
