package CharacterArray25;

public class TabulationFib {
    
    static int tabulationFib(int n)
    {
        int[] arr = new int[n+1];

        arr[0] = 0;
        arr[1] = 1;

        for(int i = 2; i <= n; i++)
        {
            arr[i] = arr[i-1] + arr[i - 2];
        }

        return arr[n];
    }

    static int getTotalWaysToClimbAStares(int n)
    {
        int[] arr = new int[n+1];
        arr[0] = 1;
        arr[1] = 1;
        for(int i = 2; i <= n; i++)
        {
            arr[i] = arr[i-1] + arr[i - 2];

        }
        return arr[n];
    }
    public static void main(String[] args) {
        
        System.out.println(tabulationFib(48));

        System.out.println(getTotalWaysToClimbAStares(5));
    }
}
