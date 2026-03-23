import java.util.ArrayList;

public class collections{
    ArrayList<Integer> list = new ArrayList<Integer>();
    public collections(){
        
        list.add(1);
        list.add(2);
        list.add(3);
        list.add(4);
        list.add(5);
        //printList(list);
    }

    public <T> void printList(ArrayList<T> list){
        for(T element : list){
            if (((Integer) element) % 2 == 0){
                System.out.println(element + " is even");
            } else {
                System.out.println(element + " is odd");
            }
        
    
    
        }
    }   
    public <T> void exchangePos(ArrayList<T> list, int pos1, int pos2){
        T temp = list.get(pos1);
        list.set(pos1, list.get(pos2));
        list.set(pos2, temp);
    }
    public static void main(String[] args) {
        collections c = new collections();
        c.printList(c.list);
        
        c.exchangePos(c.list, 0, 4);
        System.out.println("After exchanging positions:");
        c.printList(c.list);

    }

}