package database;

import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.*;

public final class DBUtils {
    private DBUtils() {
    }
    private static PreparedStatement prepareStatement(String query, Object... params) throws SQLException {
        PreparedStatement statement = DBManager.getConnection().prepareStatement(query);
        for (int i = 0; i < params.length; i++) {
            statement.setObject(i + 1, params[i]);
        }
        return statement;
    }
    public static String getSingleValue(String query, Object... params){
        try {
            PreparedStatement statement = prepareStatement(query, params);
            var resultSet = statement.executeQuery();
            if(resultSet.next()) {
                return resultSet.getString(1);
            }
            return null;
        } catch (SQLException e) {
            throw new RuntimeException("Failed to Execute query", e);
        }
    }
    public static Map<String,Object> getRow(String query, Object... params){
        try {
            PreparedStatement statement = prepareStatement(query, params);
            var resultSet = statement.executeQuery();
            if(resultSet.next()) {
                var metaData = resultSet.getMetaData();
                int columnCount = metaData.getColumnCount();
                Map<String,Object> rowMap = new HashMap<>();
                for(int i=1;i<=columnCount;i++){
                    String columnName = metaData.getColumnName(i);
                    Object value = resultSet.getObject(i);
                    rowMap.put(columnName,value);
                }
                return rowMap;
            }
            return null;
        } catch (SQLException e) {
            throw new RuntimeException("Failed to Execute query", e);
        }
    }
    public static List<Map<String, Object>> getRows(String query, Object... params){
        try{
            PreparedStatement statement = prepareStatement(query, params);
            var resultSet = statement.executeQuery();
            var metaData = resultSet.getMetaData();
            int columnCount = metaData.getColumnCount();
            List<Map<String,Object>> rowsList = new ArrayList<>();
            while(resultSet.next()){
                Map<String,Object> rowMap = new HashMap<>();
                for(int i=1;i<=columnCount;i++){
                    String columnName = metaData.getColumnName(i);
                    Object value = resultSet.getObject(i);
                    rowMap.put(columnName,value);
                }
                rowsList.add(rowMap);
            }
            return rowsList;
        } catch (SQLException e) {
            throw new RuntimeException("Failed to Execute query", e);
        }
    }
}
