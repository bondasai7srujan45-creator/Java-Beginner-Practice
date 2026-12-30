import java.util.Scanner;

class special_num
{
   public static void main(String[] args)
   {
      Scanner sc = new Scanner(System.in);
      
      System.out.println("Enter the num u want to find whether Special or not:");
      int num = sc.nextInt();
      sc.nextLine();
    
      int last_num = 0;
      int d = 0;

   
      while(num > 0)
      {
        last_num = num % 10;
        d = d + last_num;
        
        num = num/10;
      }
       
        if(d % 2 == 0)
        {
           System.out.println("It is a special num");
        }
        
        else
        {
           System.out.println("It is not a special num");
        }
    
       sc.close();
     }
}
         