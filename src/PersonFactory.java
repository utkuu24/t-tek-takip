
public abstract class PersonFactory {
    public abstract Person createPerson(int id, String number, String name, String surname, String extra1, String extra2, String extra3);

    public static PersonFactory getFactory(String type) {
        if (type.equals("user")) return new UserFactory();
        if (type.equals("customer")) return new CustomerFactory();
        return null;
    }
}