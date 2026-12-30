import java.util.Scanner;

class basic_arithmetic_operations 
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the num1:");
        int num1 = sc.nextInt();
        sc.nextLine();

        System.out.println("Enter the num2:");
        int num2 = sc.nextInt();
        sc.nextLine();

        System.out.println("Enter which operator u want to use:");
        String opt = sc.next();
     
        if(opt.equals("+"))
        {
           System.out.println("The sum of two nums:" + (num1+num2));
        }

        else if(opt.equals("-"))
        {
           System.out.println("The difference of two nums:" + (num1-num2));
        }

        else if(opt.equals("*"))
        {
           System.out.println("The product of two nums:" + (num1*num2));
        }
     
        else if(opt.equals("/"))
        {
           System.out.println("The result obtained after division:" + (num1/num2));
        }

        else
        {
           System.out.println("Invalid input");
        }

        sc.close();
     }
}



