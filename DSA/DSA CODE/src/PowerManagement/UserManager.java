package PowerManagement;

import java.util.*;
import java.io.*;

public class UserManager {

    static HashMap<String,User> users = new HashMap<>();
    static String file = "users.txt";

    public static void loadUsers(){

        try{

            File f = new File(file);
            if(!f.exists()) return;

            Scanner sc = new Scanner(f);

            while(sc.hasNextLine()){

                String line = sc.nextLine();
                String[] data = line.split(",");

                User u = new User(
                        data[0],data[1],data[2],
                        data[3],data[4],data[5],data[6]
                );

                if(data.length > 7){

                    String[] loadArr = data[7].split("\\|");

                    for(String l:loadArr)
                        u.loads.add(Integer.parseInt(l));
                }

                users.put(u.username,u);
            }

            sc.close();

        }catch(Exception e){
            System.out.println("Error loading users");
        }
    }

    public static void saveUsers(){

        try{

            FileWriter fw = new FileWriter(file);

            for(User u:users.values()){

                StringBuilder loadStr = new StringBuilder();

                for(int i=0;i<u.loads.size();i++){

                    loadStr.append(u.loads.get(i));

                    if(i!=u.loads.size()-1)
                        loadStr.append("|");
                }

                fw.write(
                        u.fullName+","+u.username+","+u.email+","
                        +u.mobile+","+u.password+","+u.meter+","
                        +u.type+","+loadStr+"\n"
                );
            }

            fw.close();

        }catch(Exception e){
            System.out.println("Error saving users");
        }
    }

    public static void register(String f,String u,String e,String m,String p,String type){

        for(User existing:users.values()){

            if(existing.username.equals(u)){
                System.out.println("Username already exists");
                return;
            }

            if(existing.email.equals(e)){
                System.out.println("Email already exists");
                return;
            }

            if(existing.mobile.equals(m)){
                System.out.println("Mobile already exists");
                return;
            }
        }

        String meter = generateMeterCode();

        User user = new User(f,u,e,m,p,meter,type);

        users.put(u,user);

        saveUsers();

        System.out.println("Registration Successful");
        System.out.println("Meter Code: "+meter);
    }

    public static User login(String u,String p){

        if(!users.containsKey(u)){
            System.out.println("Username not registered");
            return null;
        }

        User user = users.get(u);

        if(!user.password.equals(p)){
            System.out.println("Incorrect password");
            return null;
        }

        return user;
    }

    public static String generateMeterCode(){

        long time = System.currentTimeMillis();
        return "MTR"+String.valueOf(time).substring(7);
    }

}