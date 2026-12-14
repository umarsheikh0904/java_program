import java.util.*;
public class ArrarImplementationofCircularQueue {
  public static class CQueue{
   int f=-1;
   int r=-1;
   int size=0;
   int[] arr=new int[5];
   int n=arr.length;
   public void add(int x) throws Exception{
    if(size==0){
        f=r=0;
        arr[0]=x;
    }
    else if(size==n){
        throw new Exception("Queue is full");
    }
    else if(r<n-1){
     arr[++r]=x;
    }
    else if(r==n-1){
        r=0;
        arr[0]=x;
    }
    size++;
   }
   public int remove() throws Exception{
       if(size==0){
        throw new Exception("Queue is Empty");
       }
       else if(f==n-1){
        int val=arr[f];
        f=0;
        size--;
        return val;
       }
       else{
        int val=arr[f];
        f++;
        size--;
        return val;
       }
   }
   public int peek() throws Exception{
    if(size==0){
        throw new Exception("Queue is empty");
    }
    int val=arr[f];
    return val;
   }
   public boolean isEmpty(){
    if(size==0) return true;
    else return false; 
   }
   public void display(){
    if(size==0){
        System.out.println("queue is empty");
    }
     if(f<=r){
        for(int i=f;i<=r;i++){
            System.out.print(arr[i]+" ");
        }
        System.out.println();
     }
     else{
        for(int i=f;i<n;i++){
            System.out.print(arr[i]+" ");
        }
        for(int j=0;j<=r;j++){
            System.out.print(arr[j]+" ");
        }
        System.out.println();
     }
   }
  }  
  public static void main(String[] args) throws Exception {
    CQueue q=new CQueue();
    q.add(1);
    q.add(2);
    q.add(3);
    q.add(4);
    q.add(5);
    q.display();
    q.remove();
    q.remove();
    q.display();
    q.add(6);
    q.add(7);
    q.display(); // In array-> 6 7 3 4 5 but in queue ->3 4 5 6 7
   // System.out.println(q.size);
   // System.out.println(q.peek());
   for(int i=0;i<q.arr.length;i++){
     System.out.print(q.arr[i]+" ");
   }
  }
}
