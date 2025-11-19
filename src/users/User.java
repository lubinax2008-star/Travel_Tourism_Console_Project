package users;

import java.util.*;
import java.time.*;
import java.time.format.*;
import utils.*;   
import models.*;
public class User {
    String userId, name, email, password;

  public  User(String userId, String name, String email, String password) {
        this.userId = userId;
        this.name = name;
        this.email = email;
        this.password = password;
    }
        public String getEmail() {
        return email;
    }

    public String getPassword() {
        return password;
    }

    boolean login(String email, String password) {
        try {
            return this.email.equals(email) && this.password.equals(password);
        } catch (Exception e) {
            System.out.println("Login error: " + e.getMessage());
            return false;
        }
    }
}

