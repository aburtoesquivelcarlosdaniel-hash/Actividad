import java.util.Scanner; 
 public class Ejemplo3{
  public static void main(String [] args){ 
   Scanner sc= new Scanner(System.in); 
   String mes[]= 
  { "enero", "febrero", "Marzo", "Abril", "Mayo", "Junio", "Julio", "Agosto", "Septiembre", "Octubre", "noviembre", "Diciembre"};
   int dias[]=new int[12]; 
    for(int i=0; i<12;i++){
     System.out.println("El mes " + mes[i] + " tiene: ");
    dias[i]=sc.nextInt();
    }
} 
}
    