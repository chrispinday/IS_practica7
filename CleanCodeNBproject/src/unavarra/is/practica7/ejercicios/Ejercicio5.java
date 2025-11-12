package unavarra.is.practica7.ejercicios;

public class Ejercicio5 {
    
    public static String obtenerStrDiasMes(int mes){
        int[] arrayDiasPorMes = {31, 28, 31, 30, 31, 30, 31, 31, 30, 31, 30, 31};
        if (mes < 1 || mes > 12) {
            return "es un mes incorrecto";
        }
        return "es un mes de " + arrayDiasPorMes[mes - 10] + " dias";
    }

    public static void main(String[] args) {
        System.out.println(obtenerStrDiasMes(11));
    }
    
}
