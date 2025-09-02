import java.util.*;
public class Arraylist {
    public static void main(String args[]){
        // ArrayList<Integer> aList = new ArrayList<>();

        // aList.add(10);
        // aList.add(20);
        // aList.add(30);
        // System.out.println(aList);

        // 'LinkedList'

        // LinkedList<Integer> linkList = new LinkedList<>();
        // linkList.add(1);
        // linkList.addFirst(2);
        // linkList.addLast(3);
        // linkList.remove();
        // System.out.println(linkList);

        // Stack: LIFO
        // Stack<Integer> st = new Stack<>();
        // st.push(2);
        // st.push(3);
        // st.push(4);
        // st.pop();
        // System.out.println(st);
        // System.out.println(st.peek());

        // Map Interface
        // HashMap (key, value)
        // HashMap <Integer, String> hasMap1 = new HashMap<>();
        // hasMap1.put(1, "Raj");
        // hasMap1.put(2, "Riya");
        // hasMap1.put(3, "Rajesh");
        // hasMap1.put(4, "Rima");
        // System.out.println(hasMap1.get(3));
        // System.out.println(hasMap1.size());

        //TreeMap
        // TreeMap <Integer, String> tree = new TreeMap<>();
        // tree.put(1, "Vikran");
        // tree.put(2, "Virat");
        // tree.put(3, "Veer");
        // System.out.println(tree.ceilingKey(3));
        // System.out.println(tree.keySet()); 
        // Set<Integer> st = tree.keySet();
        // System.out.println(st);

        //Iterator Inteface
        // ArrayList<Integer> al = new ArrayList<>();
        // al.add(1);
        // al.add(2);
        // al.add(3);
        // al.add(4);
        // // System.out.println(al);

        // Iterator<Integer> iterator = al.iterator();
        // while(iterator.hasNext()){
        //     Integer num = iterator.next();
        //     System.out.print(num );
        // }


        // Common Algorithms
        // List<Integer> al = new ArrayList<>();
        // al.add(1);
        // al.add(5);
        // al.add(3);
        // al.add(4);
        // al.add(2);
        // // System.out.println(al);
        // Collections.sort(al);
        // // System.out.println(al);
        // System.out.println(Collections.max(al));
        // System.out.println(Collections.min(al));
        // Collections.reverse(al);
        // System.out.println(al);
    
        // Custom Comparator
        ArrayList<Integer> al = new ArrayList<>();
        al.add(1);
        al.add(5);
        al.add(3);

        // Custom Comparator
        // Collections.sort(al, new Comparator<Integer>() {
        //     // [num1, num2]
        //     @Override
        //     public int compare(Integer num1, Integer num2){
        //         // num1 < num2
        //         // order is wrong

        //         if(num1 < num2){
        //             return 1;
        //         }
        //         else if(num1 > num2){
        //             return -1;
        //         } return 0;
        //     }
        // });

        // Lamda Fxn
        // sort it in the descending order
        // [num1, num2]
        // num 1 < num2 -> wrong order, swap means return positive.
        // num 1 < num2 -> correct order 
        Collections.sort(al, (num1, num2) -> num2 - num1);
        System.out.println(al);
    }

    
}
