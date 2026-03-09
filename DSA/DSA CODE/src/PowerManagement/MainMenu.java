package PowerManagement;

import java.util.*;

public class MainMenu {

    public static void main(String[] args){

        Scanner sc = new Scanner(System.in);

        UserManager.loadUsers();

        while(true){

            System.out.println("\n===== POWER MANAGEMENT SYSTEM =====");
            System.out.println("1 Register");
            System.out.println("2 Login");
            System.out.println("3 Admin Login");
            System.out.println("4 Exit");

            int ch = sc.nextInt();

            if(ch==1){

    sc.nextLine();   // clear buffer

    System.out.print("Full Name: ");
    String f = sc.nextLine();

    System.out.print("Username: ");
    String u=sc.next();

    System.out.print("Email: ");
    String e=sc.next();

    System.out.print("Mobile: ");
    String m=sc.next();

    System.out.print("Password: ");
    String p=sc.next();

    System.out.print("Type: ");
    String t=sc.next();

    UserManager.register(f,u,e,m,p,t);
}

            else if(ch==2){

                System.out.println("Username: ");
                String u=sc.next();

                System.out.println("Password: ");
                String p=sc.next();

                User user = UserManager.login(u,p);

                if(user==null) continue;

                LoadManager.simulateLoad(user);

                while(true){

                    System.out.println("\n1 Display Loads");
                    System.out.println("2 Generate Bill");
                    System.out.println("3 Add Report");
                    System.out.println("4 View Reports");
                    System.out.println("5 Logout");

                    int op=sc.nextInt();

                    if(op==1)
                        LoadManager.displayLoads(user);

                    else if(op==2)
                        BillManager.generateBill(user);

                    else if(op==3){
                        sc.nextLine();   // clear buffer
                        System.out.print("Enter Report: ");
                        String r = sc.nextLine();
                        ReportManager.addReport(user,r);}                           
                    else if(op==4)
                        ReportManager.viewReports(user);

                    else if(op==5)
                        break;
                }
            }

            else if(ch==3){

                System.out.print("Admin Username: ");
                String a=sc.next();

                System.out.print("Password: ");
                String p=sc.next();

                if(a.equals("admin") && p.equals("admin123")){

                    System.out.println("Admin Login Success");

while(true){

    System.out.println("\n--- ADMIN MENU ---");
    System.out.println("1 View Users");
    System.out.println("2 View All Reports");
    System.out.println("3 Search User by Meter ID");
    System.out.println("4 Logout");

    int op=sc.nextInt();

        if(op==1)
        AdminPanel.showUsers();

        else if(op==2)
        AdminPanel.showAllReports();

        else if(op==3){

        System.out.print("Enter Meter ID: ");
        String meter = sc.next();

        AdminPanel.searchUserByMeter(meter);

    }

    else if(op==4){
        System.out.println("Admin Logged Out");
        break;
            }

            }
                }
            }

            else if(ch==4)
                break;
        }
    }
}