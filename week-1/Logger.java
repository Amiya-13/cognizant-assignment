public class Logger {
    // 1. Private static instance of the class
    private static Logger instance;

    // 2. Private constructor prevents instantiation from other classes
    private Logger() {
        System.out.println("Logger initialized.");
    }

    // 3. Public static method to get the instance
    public static Logger getInstance() {
        // Create the instance if it doesn't exist yet (Lazy Initialization)
        if (instance == null) {
            instance = new Logger();
        }
        return instance;
    }

    // A sample method to demonstrate logging
    public void log(String message) {
        System.out.println("[LOG]: " + message);
    }
}
public class Main {
    public static void main(String[] args) {
        System.out.println("--- Testing Singleton Pattern ---");

        // Attempt to get two instances of the Logger
        Logger logger1 = Logger.getInstance();
        Logger logger2 = Logger.getInstance();

        // Test the functionality
        logger1.log("First log message.");
        logger2.log("Second log message.");

        // Verify that both variables hold the same instance
        if (logger1 == logger2) {
            System.out.println("SUCCESS: Both logger1 and logger2 point to the same memory instance.");
        } else {
            System.out.println("FAILURE: Different instances were created.");
        }
    }
}
