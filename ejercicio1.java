public class ejercicio1 {

    public static void main(String[] args) {
        int edad =Integer.parseInt(System.console().readLine("Tu edad:" ));
        //Operadores de compàracion 
        //Mayor que: >
        //Menor que <
        //Menor o igual que: <==
        //Igual ==
        //Desigual: !=
        if (edad >= 18) {
            System.out.println("Puedes pasar");
            
        } else {
            System.out.println ("No puedes pasar");
            }

            System.out.println("hasta luego");
    }
}