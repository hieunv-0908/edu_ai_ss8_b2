package re.edu_ai_ss8_b2;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class TransactionRepository {

    private Connection connection;

    public void saveTransaction(String transactionId, Long userId, double amount) throws Exception {
        // Kiểm tra xem userId có tồn tại trong bảng Users hay không trước khi INSERT
        String checkUserSql = "SELECT id FROM users WHERE id = ?";
        PreparedStatement checkPs = connection.prepareStatement(checkUserSql);
        checkPs.setLong(1, userId);
        ResultSet rs = checkPs.executeQuery();

        if (!rs.next()) {
            throw new UserNotFoundException("User with ID " + userId + " does not exist");
        }

        // Nếu user tồn tại, thực hiện INSERT transaction
        String sql = "INSERT INTO transactions (id, user_id, amount) VALUES (?, ?, ?)";
        PreparedStatement ps = connection.prepareStatement(sql);
        ps.setString(1, transactionId);
        ps.setLong(2, userId);
        ps.setDouble(3, amount);
        ps.executeUpdate();
    }

}