import java.util.ArrayList;

public class MainStackGenerics {
   
    
    public static void main(String[] args) {
        int[] arr = {1,1,1,1};
        StackGenerics<Integer> mystack = new StackGenerics<Integer>(10);
        mystack.push(10);
        mystack.push(20);
        mystack.push(30);
        mystack.push(40);

        
        Integer value = mystack.peek();

        System.out.println(mystack.peek());
        System.out.println(value);

        StackGenerics<String> mystack1 = new StackGenerics<>(10);
        mystack1.push("praveen");
        String name = mystack1.peek();
        System.out.println(name);

        ArrayList <Integer> list = new ArrayList<>();
        list.add(10);
        list.add(20);
        list.add(30);
        list.add(40);
        list.add(50);
        list.add(60);
        System.out.println(list.indexOf(60));
       
    }
}


