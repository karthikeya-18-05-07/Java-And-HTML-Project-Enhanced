package PowerManagement;

import java.util.*;

public class User {

    String fullName;
    String username;
    String email;
    String mobile;
    String password;
    String meter;
    String type;

    ArrayList<Integer> loads = new ArrayList<>();
    LinkedList<String> reports = new LinkedList<>();

    public User(String f,String u,String e,String m,String p,String meter,String t){

        fullName = f;
        username = u;
        email = e;
        mobile = m;
        password = p;
        this.meter = meter;
        type = t;

    }

}