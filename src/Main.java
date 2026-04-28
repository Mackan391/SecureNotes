void main() {
    Scanner scanner = new Scanner(System.in);
    UserService userService = new UserService();
    NoteService noteService = new NoteService();

    boolean running = true;

    while (running) {
        IO.println("\nVälkommen till SecureNotes!");
        IO.println("\n--- Dina Anteckningar ---");
        IO.println("1. Registrera");
        IO.println("2. Logga in");
        IO.println("3. Avsluta");
        IO.print("Välj: ");

        String choice = scanner.nextLine();

        switch (choice) {
            case "1":
                IO.print("Användarnamn: ");
                String newUsername = scanner.nextLine();

                IO.print("Lösenord: ");
                String newPassword = scanner.nextLine();

                boolean registered = userService.registerUser(newUsername, newPassword);

                if (registered) {
                    IO.println("\nRegistrering lyckades.");
                }
                break;

            case "2":
                IO.print("Användarnamn: ");
                String username = scanner.nextLine();

                IO.print("Lösenord: ");
                String password = scanner.nextLine();

                User loggedInUser = userService.loginUser(username, password);

                if (loggedInUser != null) {
                    IO.println("Inloggning lyckades.");
                    userMenu(scanner, loggedInUser, noteService);
                } else {
                    IO.println("Fel användarnamn eller lösenord.");
                }
                break;

            case "3":
                running = false;
                IO.println("Programmet avslutas.");
                break;

            default:
                IO.println("Ogiltigt val.");
        }
    }

    scanner.close();
}

public static void userMenu(Scanner scanner, User user, NoteService noteService) {
    boolean loggedIn = true;

    while (loggedIn) {
        IO.println("\n--- Meny ---");
        IO.println("1. Skapa anteckning");
        IO.println("2. Visa mina anteckningar");
        IO.println("3. Logga ut");
        IO.print("\nVälj: ");

        String choice = scanner.nextLine();

        switch (choice) {
            case "1":
                IO.print("Skriv din anteckning: ");
                String content = scanner.nextLine();
                noteService.createNote(user.getId(), content);
                break;

            case "2":
                noteService.showUserNotes(user.getId());
                break;

            case "3":
                loggedIn = false;
                IO.println("Du loggades ut.");
                break;

            default:
                IO.println("Ogiltigt val.");
        }
    }
}