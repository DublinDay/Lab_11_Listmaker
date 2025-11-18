import com.sun.jdi.IntegerValue;

import java.util.ArrayList;
import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        boolean result;
        do {
            ArrayList<String> myArrList = new ArrayList<>();
            Scanner in = new Scanner(System.in);
            String choice = " ";
            String item = " ";
            int delete = 0;
            int ins = 0;
            boolean done = true;
            do {
                choice = SafeInput.getRegExString(in, "Would you like to [A]dd,[D]elete,[I]nsert,or [P]rint item to list. Or would you like to [Q]uit", "[AaDdIiPpQq]");
                if (choice.equalsIgnoreCase("a")) {
                    item = SafeInput.getNonZeroLenString(in, "Okay, enter an item to add");
                    myArrList.add(item);
                    display(myArrList);
                    done = false;
                } else if (choice.equalsIgnoreCase("d")) {
                    delete = SafeInput.getInt(in, "Okay, enter an item to delete");
                    myArrList.remove(delete);
                    display(myArrList);
                    done = false;
                } else if (choice.equalsIgnoreCase("i")) {
                    item=SafeInput.getNonZeroLenString(in,"Okay, enter your item");
                    ins = SafeInput.getInt(in, "Now, enter where you want your item ");
                    myArrList.add(ins,item);
                    display(myArrList);
                    done = false;
                } else if (choice.equalsIgnoreCase("p")) {
                    System.out.println("Okay, displaying list");
                    display(myArrList);
                    done = false;
                } else if (choice.equalsIgnoreCase("q")) {
                    done = true;
                }
            } while (!done);
            result=SafeInput.getYNConfirm(in, "Are you sure you want to quit?");
            display(myArrList);


        }while(!result);

    }
    public static void display(ArrayList<String> MyArrList){
                System.out.println("There are currently "+MyArrList.size()+" grades in the list");
                for(int i=0;i<MyArrList.size();i++){
                    System.out.println("Item "+ (i)+ ": "+MyArrList.get(i));
        }
    }
}