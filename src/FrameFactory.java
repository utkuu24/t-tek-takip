
public abstract class FrameFactory {
    public abstract void openFrame(String name, String id);

    public static FrameFactory getFactory(String accountType) {
        if (accountType.equals("0")) return new UserFrameFactory();
        if (accountType.equals("1")) return new AdminFrameFactory();
        return null;
    }
}