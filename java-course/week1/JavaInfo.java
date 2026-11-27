/**
 * Retrieves and prints key Java runtime and operating system properties
 * using System.getProperty().
 *
 * @author Bill Waweru
 * @date 2026-11-26
 */
public class JavaInfo {

    /**
     * Entry point of the program. Queries and displays java.version,
     * java.home, and os.name system properties.
     *
     * @param args command-line arguments (not used)
     */
    public static void main(String[] args) {
        // Retrieve the Java Runtime Environment version
        String version = System.getProperty("java.version");

        // Retrieve the Java installation directory
        String javaHome = System.getProperty("java.home");

        // Retrieve the host operating system name
        String osName = System.getProperty("os.name");

        // Print the collected environment information
        System.out.println("Java Version: " + version);
        System.out.println("Java Home: " + javaHome);
        System.out.println("Operating System: " + osName);
    }
}
