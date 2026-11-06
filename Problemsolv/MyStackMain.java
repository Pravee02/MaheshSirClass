public class MyStackMain {
    
    public static void main(String[] args) {
        int[] arr = {1,1,1,1};
        MyStack mystack = new MyStack(arr.length);
        boolean result = mystack.isPalindrome(arr);
        System.out.println(result);
        

        int[] arr1 = {1,2,3,4};
        mystack.reverseArray(arr1);
        for(int i : arr1)
        {
            System.out.print(i +  " ");
        }

        // equation balance ?
        System.out.println();
        String equ = "(a+b) + (a-b)";
        MyStack equation = new MyStack(equ.length());
        boolean isequBal = equation.isBalance(equ);
        System.out.println(isequBal);
    }
}
