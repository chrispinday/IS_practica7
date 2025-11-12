package unavarra.is.practica7.ejercicios;

public class Ejercicio3 {

    public static String horaMinutoSegundo(int h, int m, int s){
        if (h<0 || h >=24) {
            return "hora incorrecta";
        }
        if (m<0 || m >=60) {
            return "minutos incorrectos";
        }
        if (s<0 || s >=60) {
            return "segundos incorrectos";
        }
        return "correcto";
    }

    public static void main(String[] args) {
        System.out.println(horaMinutoSegundo(9,34,23));
        System.out.println(horaMinutoSegundo(25,34,23));
    }
    
}
