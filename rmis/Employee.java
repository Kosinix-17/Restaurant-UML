package rmis;

public abstract class Employee {
    private int id;
    private String name;
    private String login;
    private String passwordHash;

    public Employee(int id, String name, String login, String passwordHash) {
        this.id = id;
        this.name = name;
        this.login = login;
        this.passwordHash = passwordHash;
    }

    /** Compare le hash fourni au hash stocké. */
    public boolean authenticate(String login, String passwordHash) {
        return this.login.equals(login) && this.passwordHash.equals(passwordHash);
    }

    /** Version du diagramme : authenticate(): boolean (sans paramètre). */
    public boolean authenticate() {
        return login != null && !login.isEmpty() && passwordHash != null;
    }

    public int getId() { return id; }
    public String getName() { return name; }
    public String getLogin() { return login; }
    public String getPasswordHash() { return passwordHash; }
    public void setName(String name) { this.name = name; }
    public void setLogin(String login) { this.login = login; }
    public void setPasswordHash(String passwordHash) { this.passwordHash = passwordHash; }
}
