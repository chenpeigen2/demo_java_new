package featuretest.extend;

public class SUB extends BASE {
    private final String mLifecycleRegistry = new String("bde");

    @Override
    public String getLifecycle() {
        return super.getLifecycle();
    }

    public static void main(String[] args) {
        SUB s = new SUB();
        System.out.println(s.getLifecycle());
    }
}
