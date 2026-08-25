package database.queries;

public class UserQueries {
    private UserQueries() {
    }
    public static final String GET_USER_BY_ID = "SELECT * FROM users WHERE id = ?";
    public static final String GET_ALL_USERS = "SELECT * FROM users";
    public static final String INSERT_USER = "INSERT INTO users (username, email, password) VALUES (?, ?, ?)";
    public static final String UPDATE_USER = "UPDATE users SET username = ?, email = ?, password = ? WHERE id = ?";
    public static final String DELETE_USER = "DELETE FROM users WHERE id = ?";
}
