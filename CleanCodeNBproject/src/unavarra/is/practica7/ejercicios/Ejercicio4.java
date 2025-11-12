package unavarra.is.practica7.ejercicios;

public class Ejercicio4 {
    
    public static String obtenerNombreDia(int d){
        String[] arrayDias = {"lunes","martes","miercoles", "jueves", "viernes", "sabado", "domingo"};
        if (d<1 || d>7) {
            return "dia incorrecto";
        }
        return arrayDias[d-1];
        /*String resul = "";
        switch(d) {
            case 1: resul = "lunes";
                break;
            case 2: resul = "martes";
                break;
            case 3: resul = "miercoles";
                break;
            case 4: resul = "jueves";
                break;
            case 5: resul = "viernes";
                break;
            case 6: resul = "sabado";
                break;
            case 7: resul = "domingo";
                break;
            default: resul = "dia incorrecto";
                break;
        }
        return resul;*/
    }

    public static void main(String[] args) {
        System.out.println(obtenerNombreDia(3));
    }
    
}
