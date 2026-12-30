import java.util.Scanner;
class sum_even_num
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        
        System.out.println("Enter the num at which u want to end:");
        int end_num = sc.nextInt();
        sc.nextLine();
        
        int j = 0;

        for(int i = 0; i <= end_num; i++)
        {
           if( i % 2 == 0)
           {
               j += i;
           }
        }
          
         System.out.println("The Sum of all even num upto " + end_num +": "+ j);
      
     }
}
        