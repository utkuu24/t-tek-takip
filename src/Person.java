
public abstract class Person {
    protected int id;
    protected String number;
    protected String name;
    protected String surname;

    public Person(int id, String number, String name, String surname) {
        this.id = id;
        this.number = number;
        this.name = name;
        this.surname = surname;
    }

    public abstract String toString();
    public int getID() { return id; }
    public String getNumber() { return number; }
    public String getName() { return name; }
    public String getSurname() { return surname; }
    
}