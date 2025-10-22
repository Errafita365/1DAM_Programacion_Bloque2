public class ejercicio11 {
    public static void main(String[] args) {
        int dorsal = Integer.parseInt(System.console().readLine("Introduce un dorsal"));

        switch (dorsal) {
            case 1:
            System.out.println("Courtuois");
            break;
            case 2:
            System.out.println("Mariano");
            break;

            default:
            System.out.println("No existen jugador con ese dorsal");
            break;
        }
    }
}
