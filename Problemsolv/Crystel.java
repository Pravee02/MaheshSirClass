import java.util.Arrays;
public class Crystel {
    
static int crystelProblem(int[] arr,int n, int k)
{
    int resonence = 0;
    int energy = 0;
    Arrays.sort(arr);

    for(int i = 0; i <  k ; i++)
    {
        if(resonence >= arr[i])
        {
            resonence++;
        }
        else
        {
            while(resonence < arr[i])
            {
                resonence++;
                energy++;
            }
            resonence++;
        }
    }
    return energy;
}
public static void main(String[] args) {
        
    int arr[] = {10, 4, 7, 3, 12};
    int k = 2;
    int n = 4;
    System.out.println(crystelProblem(arr, n, k));
    }
}
