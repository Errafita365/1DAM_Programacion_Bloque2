/*
Programa que te pide una contraseña y te dice si has acertado (la contraseña la tiene guardada en una variable desde el principio).
Tienes 3 intentos (3 repeticiones). Si te equibocas pasa al segundo intento y si finalizas los intentos se acaba el programa.
Si aciertas (independientemente del intento que sea), te dice que has acertado y ya no te pregunta más
*/
public class ejercicio27 {
    public static void main(String[] args) {
        boolean numerointento = false;
        String contraseña = ("rafita te ha camelao");

        for (int i = 0; i < 3; i++) {

            String intento = System.console().readLine("Introduce la contraseña:");
            if (intento.equals(contraseña)) {
                System.out.println("Has acertado la contraseña");
                numerointento = true;
                break;

            } else {
                System.out.println("Contraseña incorrecta, vuelve a intentarlo");

            }
        }
        System.out.println("Fin del programa");

    }
}
