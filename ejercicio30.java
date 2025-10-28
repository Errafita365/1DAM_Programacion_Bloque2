public class ejercicio30 {
    public static void main(String[] args) {
        String apagar = (System.console().readLine("¿Seguro que quieres apagar el sistema? "));
        
                while (!apagar.equals("si")) {
            System.out.println("¿Seguro que quieres apagar el sistema? ");
            apagar = (System.console().readLine());

        }

        System.out.println("Apagando el sistema");

    }
}
