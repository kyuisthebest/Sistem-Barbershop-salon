package model;

public class Admin extends Orang {
    private String password;

    public Admin(String id, String nama, String noHp, String password) {
        super(id, nama, noHp);
        this.password = password;
    }
    public boolean login(String pw) { return password.equals(pw); }
    @Override public String getPeran() { return "Admin"; }
}
