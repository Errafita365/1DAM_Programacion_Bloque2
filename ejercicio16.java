public class ejercicio16 {
    public static void main(String[] args) {
        int numeroAletorio = (int) (Math.random()*3 + 1);
        
        if (numeroAletorio ==1) {
            System.out.println("piedra");
              }else if (numeroAletorio ==2) {
                System.out.println("papel");
            } else if (numeroAletorio ==3) {
                System.out.println("tijera");
            }
        
        
    }
}
