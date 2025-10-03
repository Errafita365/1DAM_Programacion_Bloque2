public class ejercicio9 {
    public static void main(String[] args) {
        
        int producto= Integer.parseInt(System.console().readLine("Cuanto cuesta el producto"));
        int IVA = Integer.parseInt(System.console().readLine("Cuanto cuesta mas el IVA"));
        float primeranecesidad = producto * IVA;
        float IVAdelproducto = 1.20f;

        if (producto ==1){
            System.out.println("primer producto" + IVA);
        
        }

    }
}
