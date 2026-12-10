package collections;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;

public class CommonSTudent {
    
    // Array list
    public static ArrayList<String> getCommonStudents(ArrayList<String> list1 , ArrayList<String> list2)
    {
        ArrayList<String> commonStudents = new ArrayList<>();
        for(String name : list1)
        {
            if(list2.contains(name))
            {
                commonStudents.add(name);
            }
        }

        return commonStudents;
    }

    public static ArrayList<String> getCommonStudentsFast(ArrayList<String> list1 , ArrayList<String> list2)
    {
        ArrayList<String> commonStudents = new ArrayList<>();
        HashSet<String> list1NameSet = new HashSet<>();
        for(String name : list1)
        {
            list1NameSet.add(name.toLowerCase());
        }

        for(String name : list2)
        {
            if(list1NameSet.contains(name.toLowerCase()))
            {
                commonStudents.add(name);
            }
        }

        return commonStudents;
    }

    public static ArrayList<String> getCommonStudentsSuperFast(ArrayList<String> list1 , ArrayList<String> list2)
    {
        ArrayList<String> commonStudents = new ArrayList<>();
        HashMap<String , Integer> list1NameHashMap = new HashMap<>();
        for(String list1name : list1)
        {
            list1NameHashMap.put(list1name.toLowerCase() , 1);
        }

        for(String list2name : list2)
        {
            if(list1NameHashMap.containsKey(list2name.toLowerCase()))
            {
                commonStudents.add(list2name);
            }
        }

        return commonStudents;
    }
    public static void main(String[] args) {
        ArrayList<String> batch1 = new ArrayList<>();
        batch1.add("praveen");
        batch1.add("siddharath");
        batch1.add("rohanth");
        batch1.add("ganesh");
        batch1.add("ganesh");
        //System.out.println(batch1);

        ArrayList<String> batch2 = new ArrayList<>();
        batch2.add("praveen");
        batch2.add("govinda");
        batch2.add("roshan");
        batch2.add("rohanth");
        batch2.add("praveen");


        //System.out.println(getCommonStudents(batch1,batch2));
        //System.out.println(getCommonStudentsFast(batch1,batch2));
        System.out.println(getCommonStudentsSuperFast(batch1,batch2));
        
    }


}
