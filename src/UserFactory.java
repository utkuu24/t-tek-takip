
public class UserFactory extends PersonFactory {
    public Person createPerson(int id, String number, String name, String surname, String extra1, String extra2, String extra3) {
        return new User(id, number, name, surname, extra1, extra2, extra3);
    }
}