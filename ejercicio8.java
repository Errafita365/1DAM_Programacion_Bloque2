public class ejercicio8 {
    public static void main(String[] args) {
        
        //Comparar numeros se hace con ==
        //Comporar Strings se hace con .equals() o equalsIgnoreCase()


        float ancho = Float.parseFloat(System.console().readLine("ancho"));
        float alto = Float.parseFloat(System.console().readLine("alto"));

        float precio = (ancho * alto)*0.02f;
        String escudo = System.console().readLine("Quieres escudo");

        if ( escudo.equals("si") ) {
            precio = precio+2.5f;
            System.out.println("Ok,aumentamos el precio del escudo");

        } else if ( escudo.equals("no") ) {
            System.out.println("Vale, no incluimos el escudo");

        } else {
            System.out.println("Respuesta no valida");

        }
        

    
    }
}
