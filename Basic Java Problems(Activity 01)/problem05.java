import java.util.Scanner;
class Greatest_num_finder
{
   public static void main(String[] args)
   {
        Scanner sc = new Scanner(System.in);
        
        System.out.println("Enter the number a:");
        int a = sc.nextInt();
        sc.nextLine();
   
        System.out.println("Enter the number b:");
        int b = sc.nextInt();
        sc.nextLine();

        System.out.println("Enter the number c:");
        int c = sc.nextInt();
        sc.nextLine();
  

       if(a>b && a>c)
       {
         System.out.println("The Largest num is a:" + a);
       }
     

       else if(b>c)
       {
         System.out.println("The Largest num is b:" + b);
       }
 

       else
       {
          System.out.println("The Largest num is c:" + c);
       }
       sc.close();
   }
}

        
        