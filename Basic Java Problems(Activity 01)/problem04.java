import java.util.Scanner;

class Leap_year_checker
{
      public static void main(String[] args)
      {
          Scanner sc = new Scanner(System.in);

          System.out.println("Enter the Year:");
          int year = sc.nextInt();
          sc.nextLine();
          
          if(year % 400 == 0 || (year % 4 == 0 && year % 100 != 0))
          {
               System.out.println("It is a Leap year");
          }
          else
          {
               System.out.println("It is not a Leapyear");
          }
      }
 }
          
       