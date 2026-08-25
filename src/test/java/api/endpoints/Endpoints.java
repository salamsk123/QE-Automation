package api.endpoints;


public final class Endpoints {

    private Endpoints(){}

    public static final String USERS = "/users";
    public static final String USER_BY_ID = "/users/{id}";
    public static final String LOGIN = "/auth/login";

    public static final String AUTH = "/auth";
    public static final String EMPLOYEES = "/pim/employees";
    public static final String EMPLOYEE_BY_ID = "/pim/employees/{id}";
}
