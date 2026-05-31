package entity;

import enums.UserRole;
import enums.UserStatus;

public class User {
    private int Id;

    private String  username;
    private String  fullname;
    private String password;

    private UserRole userRole;
    private UserStatus userStatus;

    public User(int Id, String username, String fullname, String password, UserRole userRole, UserStatus userStatus) {
        this.Id = Id;
        this.username = username;
        this.fullname = fullname;
        this.password = password;
        this.userRole = userRole;
        this.userStatus = UserStatus.Aktive;
    }

    public int getId() {
        return Id;
    }


    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getFullname() {
        return fullname;
    }

    public void setFullname(String fullname) {
        this.fullname = fullname;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public UserRole getUserRole() {
        return userRole;
    }

    public void setUserRole(UserRole userRole) {
        this.userRole = userRole;
    }

    public UserStatus getUserStatus() {
        return userStatus;
    }

    public void setUserStatus(UserStatus userStatus) {
        this.userStatus = userStatus;
    }

    @Override
    public String toString() {
        return "User{" +
                "id=" + Id +
                ", username='" + username + '\'' +
                ", fullname='" + fullname + '\'' +
                '}';
    }
}
