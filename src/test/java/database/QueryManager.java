package database;

import static database.queries.UserQueries.*;

public class QueryManager {
    private QueryManager() {
    }

    public static String getUserById() {
        return GET_USER_BY_ID;
    }

    public static String getAllUsers() {
        return GET_ALL_USERS;
    }

    public static String insertUser() {
        return INSERT_USER;
    }

    public static String updateUser() {
        return UPDATE_USER;
    }

    public static String deleteUser() {
        return DELETE_USER;
    }
}


