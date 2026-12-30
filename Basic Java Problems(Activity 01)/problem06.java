
class num_divisible_5
{
     public static void main(String[] args)
     {

         
         int i = 1;
         int j = 0;
        
         while(i <= 100)
         {
            if(i % 5 == 0)
            {
              j = j + 1;
            }
            i++;
            
         }
 
          System.out.println("The num of numbers divisible by 5:" + j);

         

       }
 }
     
        