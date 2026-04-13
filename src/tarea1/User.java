package tarea1;

public class User {
    
    private String user;
    private String psw;
    
    public User(String user, String psw) {
        this.user = user;
        this.psw = psw;
    }
    public boolean validate(String user, String psw) {
        if (this.user.equals(user) && this.psw.equals(psw)) {
            return true;
        }
        return false;
    }
}