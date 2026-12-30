import java.util.Scanner;

class palindrome_problem
{
      public static void main(String[] args)
      {
           Scanner sc = new Scanner(System.in);
           System.out.println("Enter the num:");
           int num = sc.nextInt();
           sc.nextLine();
           int a = num;
       
           int last_num = 0;
           int total = 0;
      
           while(num > 0)
           {
           last_num = num % 10;
           total = (total*10) + last_num;
           num = num/10;
           }
          
           if(total == a)
           {
              System.out.println("It is a palindrome");
           }
           
           else
           {
              System.out.println("It is not a palindrome");
           }
       }

}