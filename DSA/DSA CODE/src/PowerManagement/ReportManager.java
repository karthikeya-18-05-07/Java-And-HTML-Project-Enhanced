package PowerManagement;

import java.io.*;
import java.util.*;

public class ReportManager {

    static String file = "reports.txt";

    public static void addReport(User user,String report){

        try{

            FileWriter fw = new FileWriter(file,true);

            fw.write(user.meter+","+report+"\n");

            fw.close();

        }catch(Exception e){
            System.out.println("Error saving report");
        }

        System.out.println("Report Added");
    }

    public static void viewReports(User user){

        try{

            Scanner sc = new Scanner(new File(file));

            while(sc.hasNextLine()){

                String line = sc.nextLine();
                String[] data = line.split(",");

                if(data[0].equals(user.meter))
                    System.out.println(data[1]);
            }

            sc.close();

        }catch(Exception e){
            System.out.println("No reports");
        }
    }

}