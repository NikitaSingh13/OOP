public class SingletonPattern {

    // Step 2: Create a private static instance (initially null)
    private static SingletonPattern instance;

    // Step 1: Private constructor to restrict instantiation
    private SingletonPattern() {
        System.out.println("Singleton instance created");
    }

    // Step 3: Public method to provide access to instance
    public static SingletonPattern getInstance() {
        if (instance == null) {          // create only if not created
            instance = new SingletonPattern();
        }
        return instance;
    }
}
class Main {
    public static void main(String[] args) {
        SingletonPattern s1 = SingletonPattern.getInstance();
        SingletonPattern s2 = SingletonPattern.getInstance();

        System.out.println(s1 == s2); // true (both refer to same object)
    }
}
