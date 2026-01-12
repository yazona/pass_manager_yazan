import java.util.Scanner;

public class passwordManager {

    private Scanner scanner = new Scanner(System.in);

    public void run() {
        while (true) {
            System.out.println("\n1. Add password");
            System.out.println("2. Exit");
            System.out.print("Choose: ");

            int choice = scanner.nextInt();
            scanner.nextLine();

            if (choice == 1) {
                addPassword();
            } else {
                break;
            }
        }
    }

    private void addPassword() {
        System.out.print("Service: ");
        String service = scanner.nextLine();

        System.out.print("Username: ");
        String username = scanner.nextLine();

        System.out.print("Password: ");
        String password = scanner.nextLine();

        String salt = hashutil.generateSalt();
        String hash = hashutil.hashPassword(password, salt);

        filestorage.append("accounts.txt", service + ":" + username);
        filestorage.append("hashes.txt", hash);
        filestorage.append("salts.txt", salt);

        System.out.println("Password saved securely.");
    }
}
