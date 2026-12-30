import java.util.Scanner;
class bill_amount
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the amount of the 1st product u purchased: ");
        double amount1 = sc.nextDouble();
        sc.nextLine();
   
        
        System.out.println("Enter the amount of the 2nd product u purchased: ");
        double amount2 = sc.nextDouble();
        sc.nextLine();

        System.out.println("Enter the amount of the 3rd product u purchased: ");
        double amount3 = sc.nextDouble();
        sc.nextLine();
    
        if(amount1 + amount2 + amount3 >= 1000)
        {
             System.out.println("The discount is valid");

        }
     
        else
        {
            System.out.println("The discount is not valid");
        }
    }
}
               
         
        
 
      


      

        
        
        