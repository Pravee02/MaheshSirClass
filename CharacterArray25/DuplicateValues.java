package CharacterArray25;

public class DuplicateValues 
{

    static int[] getDuplicateValues(int[] arr)
    {
        int n = arr.length;
        int[] frequesncy = new int[n + 1];

        for(int i = 0; i < n; i++)
        {
            int value = arr[i];
            frequesncy[value]++;
        }
        int count = 0;
        for(int i = 0; i < frequesncy.length; i++)
        {
            if(frequesncy[i] > 1)
            {
                count++;
            }
        }

        int[] result = new int[count];
        int j = 0;
        for(int i = 0; i < frequesncy.length;i++)
        {
            if(frequesncy[i] > 1)
            {
                result[j] = i;
                j++;
            }
        }
        return result;
    }

    static  void getDuplicateNumber(int[] nums)
    {
        int n = nums.length;
        boolean frequency[] = new boolean[n + 1];

        for(int i = 0; i < n; i++)
        {
            
            int value = nums[i];
            if(frequency[value] == true)
            {
                System.out.println(nums[i]);
            }
            else
            {
                frequency[value] = true;
            }
        }

    }

    static void getDuplicateNumberUsingBigOn(int[] arr)
    {

        for(int i = 0; i < arr.length; i++)
        {
            int value = Math.abs(arr[i]);
            if(arr[value] < 0)
            {
                int duplicate = Math.abs(arr[i]);
                System.out.println(duplicate);
            }
            else{

                arr[value] = arr[value] * (-1);
            }
                
        }
    }
    public static void main(String[] args) {
        
        int[] arr = {2,2,8,5,3,3,4,7,7};
        int[] result = getDuplicateValues(arr);

       // getDuplicateNumber(arr);
        // for(int i : result)
        // {
        //     System.out.println(i);
        // }
        getDuplicateNumberUsingBigOn(arr);
    }
}
