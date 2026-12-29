
public class UserFrameFactory extends FrameFactory {
    public void openFrame(String name, String id) {
        new MainFrame(name, id);
    }
}