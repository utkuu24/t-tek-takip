
public class User extends Person {
    private String username;
    private String password;
    private String accountType;

    public User(int id, String number, String name, String surname, String username, String password, String accountType) {
        super(id, number, name, surname);
        this.username = username;
        this.password = password;
        this.accountType = accountType;
    }

    public String getAccountType() { return accountType; }
    public String getUsername() { return username; }
    public String getPassword() { return password; }

    public String toString() {
        return id + "," + number + "," + name + "," + surname + "," + username + "," + password + "," + accountType + "\n";
    }
}