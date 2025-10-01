import java.util.*;
public class ans1 {
    public static void main(String args[]) throws Exception{
        Scanner kb=new Scanner(System.in);
        HashMap<Integer,String> mpp=new HashMap<>();
        while(true){
            System.out.println("Enter 1 for adding value");
            System.out.println("Enter 2 for retriving value");
            System.out.println("Enter 3 for display");
            System.out.println("Enter 4 for exit");
            int ch=kb.nextInt();
            if(ch==4) break;

            switch(ch){
                case 1:
                    int key=kb.nextInt();
                    String name=kb.next();
                    mpp.put(key,name);
                    break;
                case 2:
                    try{
                        int key1=kb.nextInt();
                        if(!mpp.containsKey(key1)){
                            throw new KeyException("Key not found");
                        }
                        else{
                            System.out.println(mpp.get(key1));
                        }

                    }
                    catch (KeyException e){
                        System.out.println(e.getMessage());
                    }
                    break;
                case 3:
                    System.out.println(mpp);
                    break;

            }
        }
    }
}
