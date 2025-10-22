public class ejercicio15 {
   public static void main(String[] args) {
    
     int  numeroAletorio = (int) (Math.random()*10);
     //Genera un numero aletorio

     //1.Genera números de 0 al 10 (ambos incluidos)
     
     System.out.println(numeroAletorio);


          //2. Genera números del 1 al 10 (ambos incluidos)

         int  numeroAletorio2 = (int) (Math.random()*10 + 1); 
         System.out.println(numeroAletorio2);

         //3. Genera un numero aletorio del 100 al 200

         int numeroAletorio3 = (int) (Math.random()*101 + 100); 
         System.out.println(numeroAletorio3);
   } 
}
