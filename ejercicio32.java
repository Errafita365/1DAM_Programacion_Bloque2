

public class ejercicio32 {
    public static void main(String[] args) {
        
        int contadorVocales = 0;
        char caracter;
        while (true) {
            caracter = System.console().readLine("Introduce un caracter (0 para salir): ").charAt(0);
            if (caracter == '0') {
                break;
            }
            if (caracter == 'a' || caracter == 'e' || caracter == 'i' || caracter == 'o' || caracter == 'u' ||
                caracter == 'A' || caracter == 'E' || caracter == 'I' || caracter == 'O' || caracter == 'U') {
                contadorVocales++;
            }
        }
        System.out.println("Has introducido " + contadorVocales + " vocales.");
    }
}
