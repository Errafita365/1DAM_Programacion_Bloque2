public class ejercicio3 {
    public static void main(String[] args) {
        int dorsal= Integer.parseInt(System.console().readLine("Que numero de dorsal tiene"));
        
        if (dorsal ==1) {
            System.out.println("Rafa lleva el dorsal");
        } else if (dorsal ==2) {
            System.out.println("Alberto lleva el dorsal");
        } else if (dorsal ==3) {
            System.out.println("Marcos lleva el dorsal");
        } else if (dorsal ==4) {
            System.out.println("Alejandro lleva el dorsal");
        } else if (dorsal ==5) {
            System.out.println("Antonio lleva el dorsal");
        } 
        System.out.println("No has elegido nada");
    }
}
