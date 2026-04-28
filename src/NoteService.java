import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class NoteService {

    public void createNote(int userId, String content) {
        String sql = "INSERT INTO notes (user_id, content) VALUES (?, ?)";

        try (
                Connection connection = DatabaseConnection.getConnection();
                PreparedStatement preparedStatement = connection.prepareStatement(sql)
        ) {
            preparedStatement.setInt(1, userId);
            preparedStatement.setString(2, content);

            preparedStatement.executeUpdate();
            System.out.println("Anteckning sparad.");

        } catch (SQLException e) {
            System.out.println("Kunde inte spara din anteckning.");
        }
    }

    public void showUserNotes(int userId) {
        String sql = "SELECT content, created_at FROM notes WHERE user_id = ? ORDER BY created_at DESC";

        try (
                Connection connection = DatabaseConnection.getConnection();
                PreparedStatement preparedStatement = connection.prepareStatement(sql)
        ) {
            preparedStatement.setInt(1, userId);

            ResultSet resultSet = preparedStatement.executeQuery();

            System.out.println("\n--- Mina anteckningar ---");

            boolean foundNotes = false;

            while (resultSet.next()) {
                foundNotes = true;

                String content = resultSet.getString("content");
                String createdAt = resultSet.getString("created_at");

                System.out.println("Text: " + content);
                System.out.println("Skapad: " + createdAt);
                System.out.println("-------------------");
            }

            if (!foundNotes) {
                System.out.println("Du har inga antecknigar ännu.");
            }

        } catch (SQLException e) {
            System.out.println("Kunde inte hämta anteckningar.");
        }
    }
}
