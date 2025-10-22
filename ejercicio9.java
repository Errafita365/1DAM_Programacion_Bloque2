public class ejercicio9 {
    public static void main(String[] args) {
        
        int producto= Integer.parseInt(System.console().readLine("Introduce el precio del producto"));
        int IVA = Integer.parseInt(System.console().readLine("Cuanto es el IVA"));
        float primeranecesidad = producto * IVA;
        float IVAdelproducto = 1.20f;

        if (producto ==1){
            System.out.println("primer producto" + IVA);

        
        
        }

    }
}
