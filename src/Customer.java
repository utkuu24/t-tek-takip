
public class Customer extends Person{
    int cid;

    public Customer(int id, int cid , String number, String name, String surname) {
        super(id, number, name, surname);
        this.cid=cid;
    }

    public String toString() {
        return id + "," + number + "," + name + "," + surname  + "," + cid + "\n";
    }
}
