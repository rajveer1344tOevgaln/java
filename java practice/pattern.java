import java.util.Scanner;
public class pattern{
 public static void main(String[]args){
   Scanner sc = new Scanner(System.in);
   System.out.print("enter row :");
   int row = sc.nextInt(); 
   System.out.print("Enter column :");
   int col = sc.nextInt();
   for(int i = row ; i > 0 ; i--){
      for(int j = 1 ; j <= i ; j++){
        System.err.print("* ");
      }
      System.err.println();
   }
    
    }
}