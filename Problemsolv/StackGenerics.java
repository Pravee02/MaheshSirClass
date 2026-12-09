public class StackGenerics <T>{
Object[] array;
int size;
int top;

    StackGenerics(int size)
    {
        this.size = size; 
        array = new Object[size];
        top = -1; 
    }

    public  void push(T value)
    {
        if(top == size-1)
        {
            System.out.println("stack is full"); 
        }
        else
        {
            top += 1;
            array[top] = value;
            
        }
    }

    public void  pop()
    {
        if(top == -1)
        {
            System.out.println("stack is empty");
        }
        else
        {
            top -= 1;
        }
    }

    @SuppressWarnings("unchecked")
    public T peek()
    {
        if(top == -1)
        {
           return null;
        }
        
        return  (T) array[top];
        
    }
    public void print()
        {
        for(int i = 0 ; i <= top ;i++)
        {
            System.out.println(array[i]);
        }
        }
}

