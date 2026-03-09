package PowerManagement;

public class BillManager {

    public static void generateBill(User user){

        int total = 0;

        for(int l:user.loads)
            total += l;

        int rate = 5;

        if(user.type.equals("Commercial"))
            rate = 8;

        if(user.type.equals("Industrial"))
            rate = 12;

        int bill = total * rate;

        System.out.println("Total Load: "+total);
        System.out.println("Bill Amount: "+bill);

    }

}