import java.util.*;
public class BasicHash {
    static void HashMapMethods(){
      // syntax
       HashMap<String, Integer> mp=new HashMap<>();

       // Adding Elements
       mp.put("Akash",21);
       mp.put("Yash",16);
       mp.put("Lav",198);
       mp.put("siffu",19);
       mp.put("harry",18);
  
       // getting the value of a key in the HashMap
        System.out.println(mp.get("Yash"));
        System.out.println(mp.get("Lav"));
        System.out.println(mp.get("Umar"));// null

        //changing/updating the value of key in the hashmap
        mp.put("Akash",25);
       System.out.println( mp.get("Akash"));//25

       //Removing a pair from the Hashmap;
       System.out.println(mp.remove("Akash"));
       System.out.println(mp.remove("riya"));

       //checking if key in the Hashmap
       System.out.println(mp.containsKey("Akash"));// false
       System.out.println(mp.containsKey("siffu"));// true

       // adding new entey only if the new key doesn't exist
       mp.putIfAbsent("summu",100);
       mp.putIfAbsent("Yash",30);

       // get all key in the hashmap.
       System.out.println(mp.keySet());

       // get all value in the hahmap.
       System.out.println(mp.values());

       // get all entries in the hashmap
       System.out.println(mp.entrySet());

       //traversing all entries in the hashmap -multiple method.
       for(String key: mp.keySet()){
        System.out.printf("Age of %s is %d\n",key,mp.get(key));
       }


       for(Map.Entry<String,Integer> e:mp.entrySet()){
        System.out.printf("Age of %s is %d\n", e.getKey(),e.getValue());
       }
        for(var e:mp.entrySet()){
            System.out.printf("Age of %s is %d\n",e.getKey(),e.getValue());
        }
             System.out.println(mp.containsValue(45));
    }
    public static void main(String[] args) {
        HashMapMethods();
    }
    
}
