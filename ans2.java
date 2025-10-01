import java.util.*;
public class ans2 {
    public static void main(String[] args) throws Exception{
        Scanner kb=new Scanner(System.in);
        HashMap<String,Double> mpp=new HashMap<>();
        while(true){
            System.out.println("Enter 1 for adding product");
            System.out.println("Enter 2 for applying discount");
            System.out.println("Enter 3 for display");
            System.out.println("Enter 4 for exit");
            int ch=kb.nextInt();
            if(ch==4){
                break;
            }
            switch(ch){
                case 1:
                    String key=kb.nextLine();
                    double price=kb.nextDouble();
                    mpp.put(key,price);
                    break;
                case 2:
                    try{
                        String key1=kb.nextLine();
                        if(!mpp.containsKey(key1)){
                            throw new KeyException("Key not found");
                        }
                        else{
                            double price1=mpp.get(key1);
                            double percentage=kb.nextDouble();
                            if(percentage>100||percentage<0){
                                throw new IllegalArgumentException("Invalid percentage");
                            }
                            price1-=((percentage/100)*price1);
                            mpp.put(key1,price1);
                        }
                    }
                    catch(Exception e){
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
