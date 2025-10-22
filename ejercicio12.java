public class ejercicio12 {
    public static void main(String[] args) {
        int producto = Integer.parseInt(System.console().readLine("Introduce el precio del producto"));
        String IVA = (System.console().readLine("reducido o normal"));

        switch (IVA) {
            case "reducido":
            System.out.println(producto*1.10f);
            break;

            case "normal":
            System.out.println(producto*1.21f);

            default:
            System.out.println("tipo incorrecto");
            break;


        }



    }
}
