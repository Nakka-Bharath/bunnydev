
import java.util.*;


 class funct
{   
     public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);

        int [] array= new int[100];
        System.out.print("Enter number of elements in an a array:");
        int n =sc.nextInt();
        for(int i=0;i<n;i++)
        {
            array[i]=sc.nextInt();
        }

        for(int i=0;i<n;i++)
        {
            System.out.println(array[i]);
        }

        int posCount=0;
        int negCount=0;
        int zeroCount=0;
        for (int i=0;i<n;i++)
        {
            if(array[i] >=0)
            {
                posCount++;
            }
            else if (array[i] <=0)
            {
                negCount++;

            }
        

        }
        System.out.print("The positive Count is :" +posCount);


        
    }

  
}
