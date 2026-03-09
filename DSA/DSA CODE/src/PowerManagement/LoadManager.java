package PowerManagement;

import java.util.*;

public class LoadManager {

    public static void simulateLoad(User user){

        Random r = new Random();

        int load = r.nextInt(300)+50;

        user.loads.add(load);

        if(user.loads.size()>10)
            user.loads.remove(0);

        UserManager.saveUsers();
    }

    public static void displayLoads(User user){

        System.out.println("Latest Loads:");

        for(int l:user.loads)
            System.out.println(l);
    }

}