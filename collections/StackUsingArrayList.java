package collections;

import java.util.ArrayList;

public class StackUsingArrayList {
    int data;
    ArrayList<Integer> stack;
    int size;
    public StackUsingArrayList(int size)
    {
        stack = new ArrayList<>(size);
        this.size = size;
    }

    // pushing
    public void push(Integer data)
    {
        stack.addLast(data);
        System.out.println(data + " inserted");
    }


    //deleteing
    public Integer pop()
    {
        if(isEmpty())
        {
            return null;
        }
        return stack.removeLast();
    }

    // chekcing the stack is empty 
    public boolean isEmpty()
    {
        if(stack.isEmpty())
            return true;

        else
        return false;
    }

    // peek()
    public Integer peek()
    {
        return stack.getLast();
    }
    public static void main(String[] args) 
    {
    
        StackUsingArrayList obj = new StackUsingArrayList(2);
        obj.push(10);
        obj.push(20);
        obj.push(30);
        obj.push(40);

        System.out.println();
        System.out.println("is empty stack ?");
        System.out.println(obj.isEmpty());

        System.out.println();
        System.out.println("poping ");
        System.out.println(obj.pop());

        System.out.println();
        System.out.println("peek");
        System.out.println(obj.peek());

        System.out.println();
        System.out.println("displaying all elements");
        System.out.println(obj.stack);
    }

}
