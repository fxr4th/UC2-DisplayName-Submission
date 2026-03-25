public class DisplayName {
    public static void main(String[] args) {
        // Validation: Ensure the user provided a name in the CLI
        if (args.length > 0) {
            System.out.println("Hello " + args[0]);
        } else {
            System.out.println("Error: Please provide a name argument.");
        }
    }
}