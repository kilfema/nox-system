import java.net.ConnectException;
import java.sql.*;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

public class CaptureRepository {

    private static DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");

    public List<Capture> findAll() {

        List<Capture> captures = new ArrayList<>();

        String sql = "SELECT * FROM capture";

        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql);
             ResultSet resultSet = statement.executeQuery()
        ) {
            while (resultSet.next()) {

                long id = resultSet.getLong("id");
                String content = resultSet.getString("content");
                //Formatea fecha para mostrar sin segundos
                Timestamp timestamp = resultSet.getTimestamp("created_at");
                LocalDateTime createdAt = timestamp.toLocalDateTime();
                //String formattedDate = createdAt.format(formatter);

                captures.add(new Capture(id, content, createdAt));
            }

            return captures;

        } catch (SQLException e) {
            System.out.println("Error al consultar las capturas guardadas");
            e.printStackTrace();
            return null;
        }
    }

    public List<Capture> findCapturesWithText(String words) {

        String sql = "SELECT * FROM capture WHERE content ILIKE ?";
        words = words.trim();
        List<Capture> captures = new ArrayList<>();

        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement preparedStatement = connection.prepareStatement(sql)) {

            preparedStatement.setString(1, "%" + words + "%");

            try (ResultSet resultSet = preparedStatement.executeQuery()) {
                while (resultSet.next()) {

                    long id = resultSet.getLong("id");
                    String content = resultSet.getString("content");
                    Timestamp timestamp = resultSet.getTimestamp("created_at");
                    LocalDateTime createdAt = timestamp.toLocalDateTime();

                    captures.add(new Capture(id, content, createdAt));
                }

                return captures;
            }
        } catch (SQLException e) {
            System.out.println("Error al consultar las capturas guardadas");
            e.printStackTrace();
            return null;
        }
    }

    public boolean insertCapture(String content) {

        String sql = "INSERT INTO capture(content) VALUES(?)";

        try (Connection connection = DatabaseConnection.getConnection();
            PreparedStatement preparedStatement = connection.prepareStatement(sql)) {

                preparedStatement.setString(1, content);
                preparedStatement.executeUpdate();
                return true;

        } catch (SQLException e) {
            System.out.println("Error al intentar guardar la captura");
            e.printStackTrace();
            return false;
        }
    }

    public static boolean deleteCaptureById (long id) {

        String sql = "DELETE FROM capture WHERE id = ?";

        try (Connection connection = DatabaseConnection.getConnection();
            PreparedStatement preparedStatement = connection.prepareStatement(sql)) {

                preparedStatement.setLong(1, id);
                preparedStatement.executeUpdate();
                return true;

        } catch (SQLException e) {
            System.out.println("Error al intentar eliminar la captura");
            e.printStackTrace();
            return false;
        }

    }

    /*public static void showByDate(LocalDate date) {

        String sql = "SELECT * FROM capture WHERE created_at::date = ?";

        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement preparedStatement = connection.prepareStatement(sql)) {

             preparedStatement.setString(1, "'" + date + "'");

             try (ResultSet resultSet = preparedStatement.executeQuery()) {

                 while (resultSet.next()) {

                     long id = resultSet.getLong("id");
                     String content = resultSet.getString("content");

                     //Formatea fecha para mostrar sin segundos
                     Timestamp timestamp = resultSet.getTimestamp("created_at");
                     LocalDateTime createdAt = timestamp.toLocalDateTime();
                     String formattedDate = createdAt.format(formatter);
                     System.out.println(id + " | " + content + " | " + formattedDate);
                 }
             }
        } catch (SQLException e) {
            System.out.println("Error al consultar las capturas guardadas");
            e.printStackTrace();
        }

    }*/
}
