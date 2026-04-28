import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class UserService {

    public boolean registerUser(String username, String password) {
        String hashedPassword = PasswordUtil.hashPassword(password);

        String sql = "INSERT INTO users (username, password_hash) VALUES (?, ?)";

        try (
                Connection connection = DatabaseConnection.getConnection();
                PreparedStatement preparedStatement = connection.prepareStatement(sql)
        ) {
            preparedStatement.setString(1, username);
            preparedStatement.setString(2, hashedPassword);

            preparedStatement.executeUpdate();
            return true;

        } catch (SQLException e) {
            System.out.println("Kunde inte registrera användaren.");
            return false;
        }
    }

    public User loginUser(String username, String password) {
        String hashedPassword = PasswordUtil.hashPassword(password);

        String sql = "SELECT id, username FROM users WHERE username = ? AND password_hash = ?";

        try (
                Connection connection = DatabaseConnection.getConnection();
                PreparedStatement preparedStatement = connection.prepareStatement(sql)
        ) {
            preparedStatement.setString(1, username);
            preparedStatement.setString(2, hashedPassword);

            ResultSet resultSet = preparedStatement.executeQuery();

            if (resultSet.next()) {
                int id = resultSet.getInt("id");
                String foundUsername = resultSet.getString("username");

                return new User(id, foundUsername);
            }

        } catch (SQLException e) {
            System.out.println("Fel vid inloggning.");
        }

        return null;
    }
}