import java.util.Scanner;

class reverse_num
{
   public static void main(String[] args)
   {
       Scanner sc = new Scanner(System.in);
       System.out.println("Enter the num which u want to reverse:");
       int num = sc.nextInt();
       sc.nextLine();
       
       int last_num = 0;
       int total = 0;
      
       while(num > 0)
       {
           last_num = num % 10;
           total = (total*10) + last_num;
           num = num/10;
       }
  
      System.out.println("The reversed num:" + total);
    }
}