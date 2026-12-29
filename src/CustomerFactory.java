
public class CustomerFactory extends PersonFactory {
    public Person createPerson(int id, String number, String name, String surname, String extra1, String extra2, String extra3) {
        int cid = Integer.parseInt(extra1);
        return new Customer(id, cid, number, name, surname);
    }
}