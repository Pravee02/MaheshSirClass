public class MyStack {
    private int top = -1; 
    private int size;
    private int values[];

    MyStack(int size)
    {
        this.values = new int[size];
        this.size = size;
    }
    public void push(int value)
    {
        if(top == size-1)
        {
            System.out.println("stack is full");
        }
        else{
            top++;
            values[top] = value;

        }
    }

    public int peek()
    {
        if(top == -1)
        {
            return -1000;
        }
        return values[this.top];
    }

    public int pop()
    {
        if(top == -1)
        {
            return -1000;
        }
    
        int value = values[top];  // CHANGED
        top--;                    // CHANGED
        return value;   
    }

    public boolean isPalindrome(int[] arr) // 1 2 2 1
    {
        for(int i = 0; i < arr.length; i++)
        {
            push(arr[i]);
        }

        for(int i = 0; i < arr.length ; i++)
        {
            //boolean result = true;
            if(arr[i] == values[top])
            {
                pop();
            }
            else{
                return false;
            }
        }
        return true;
    }

    public void reverseArray(int[] arr)
    {
        for(int i = 0; i < arr.length; i++)
        {
            push(arr[i]);
        }
        for(int i = 0; i < arr.length; i++)
        {
            arr[i] = pop();
        }
    }

    public boolean isBalance(String equ)
    {

        if(equ == null)
        {
            return false;
        }
        boolean result = true;
        for(int i = 0; i < equ.length(); i++)
        {
            char ch = equ.charAt(i);
            if(ch == '(')
            {
                push1(ch);
                continue;
            }
            else if(ch == ')' && top > -1)
            {
                pop();
                continue;
            }
            else if(ch == ')' && top == -1)
            {
                result =  false;
                break;
            }
            // else
            // {
            //     pop();
            // }
            
        }
        if(top > -1)
        {
            result = false;
        }
        return result;
    }


    public void push1(char ch)
    {
        if(top == size-1)
        {
            System.out.println("stack is full");
        }
        else{
            top++;
            values[top] = ch;

        }
    }
    
}
