package PowerManagement;

import java.io.*;
import java.util.*;

public class AdminPanel {

    /* SORTING ALGORITHM : Bubble Sort for loads */

    public static void sortLoads(ArrayList<Integer> loads){

        for(int i=0;i<loads.size()-1;i++){
            for(int j=0;j<loads.size()-i-1;j++){

                if(loads.get(j) > loads.get(j+1)){

                    int temp = loads.get(j);
                    loads.set(j,loads.get(j+1));
                    loads.set(j+1,temp);

                }
            }
        }
    }

    public static void showUsers(){

        for(User u:UserManager.users.values()){

            System.out.println("\nMeter: "+u.meter);
            System.out.println("Name: "+u.fullName);
            System.out.println("Type: "+u.type);

            System.out.println("Loads (Sorted):");

            /* apply sorting */

            sortLoads(u.loads);

            for(int l:u.loads)
                System.out.println(l);
        }
    }

    /* SEARCHING ALGORITHM : Linear Search by Meter ID */

    public static void searchUserByMeter(String meter){

        boolean found = false;

        for(User u:UserManager.users.values()){

            if(u.meter.equals(meter)){

                System.out.println("\nUser Found");
                System.out.println("Meter: "+u.meter);
                System.out.println("Name: "+u.fullName);
                System.out.println("Type: "+u.type);

                System.out.println("Loads:");

                for(int l:u.loads)
                    System.out.println(l);

                found = true;
                break;
            }
        }

        if(!found)
            System.out.println("Meter ID not found");
    }

    public static void showAllReports(){

        try{

            Scanner sc = new Scanner(new File("reports.txt"));

            System.out.println("\nALL REPORTS");

            while(sc.hasNextLine())
                System.out.println(sc.nextLine());

            sc.close();

        }catch(Exception e){
            System.out.println("No reports found");
        }

    }

}