public class ejercicio22 {
    public static void main(String[] args) {
       
       String frase = (System.console().readLine("Que frase quieres decir"));
        int numero = Integer.parseInt(System.console().readLine("Cuantas veces quieres que lo diga"));
        for (int i = 0; i < numero; i++) {
            System.out.println(frase);
    }
}

}
