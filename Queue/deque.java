import java.util.*;

public class deque {
    public static void main(String[] args) {
        

  Deque<Integer> dq=new LinkedList<>(); 

  dq.addLast(1);
  dq.addLast(2);
  dq.addLast(3);
  dq.add(4);// last add
  System.out.println(dq);
  dq.addFirst(5);
  System.out.println(dq);
  dq.removeFirst();
  System.out.println(dq);
  System.out.println(dq.getFirst());
  System.out.println(dq.getLast());
  dq.remove(); //first element remove.
  System.out.println(dq);
  dq.removeAll(dq);
  System.out.println(dq);
}
}
