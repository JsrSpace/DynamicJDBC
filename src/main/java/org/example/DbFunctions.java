package org.example;

import javax.swing.plaf.nimbus.State;
import java.sql.*;

public class DbFunctions {

    public Connection dbConnections(String dbName, String user, String pass) {
        Connection connection = null;
        try {
            Class.forName("org.postgresql.Driver");
            connection = DriverManager.getConnection("jdbc:postgresql://localhost:5432/" + dbName, user, pass);

            if (connection != null) {
                System.out.println("Connection Established");
            }else
                System.out.println("Connection Failed");

        } catch (Exception e) {
            System.out.println(e);
        }
        return connection;
    }

    public void createTableDynamically(Connection connection, String tableName, String[] columns) {
        Statement statement = null;
        try {
            StringBuilder query = new StringBuilder("CREATE TABLE jdbcconnections." + tableName + " (");
            for (int i = 0; i < columns.length; i++) {
                query.append(columns[i]);
                if (i < columns.length - 1) {
                    query.append(", ");
                }
            }
            query.append(")");

            statement = connection.createStatement();
            statement.executeUpdate(query.toString());

            System.out.println("Table created " + tableName);
        } catch (Exception e) {
            System.out.println(e);
        }finally {
            if (statement != null) {
                try {
                    statement.close();
                } catch (SQLException e) {
                    System.out.println("Closing error " + tableName);
                }
            }
        }
    }


    public void insertValuesDynamically(Connection connection, String tableName, String[] columns, String[] values) {
        PreparedStatement statement = null;
        try {
            StringBuilder query = new StringBuilder("INSERT INTO jdbcconnections." + tableName + " (");
            for (int i = 0; i < columns.length; i++) {
                query.append(columns[i]);
                if (i < columns.length - 1) {
                    query.append(", ");
                }
            }
            query.append(") VALUES (");
            for (int i = 0; i < values.length; i++) {
                query.append("?");
                if (i < values.length - 1) {
                    query.append(", ");
                }
            }

            statement = connection.prepareStatement(query.toString());
            for (int i = 0; i < values.length; i++) {
                statement.setObject(i + 1, values[i]);
            }

            statement.executeUpdate();
            System.out.println("Values inserted into " + tableName);
        } catch (Exception e) {
            System.out.println(e);
        }
    }

    public void fetchDynamicData(Connection connection, String tableName) {
        Statement statement = null;
        ResultSet rs = null;

        try {
            String query = "SELECT * FROM jdbcconnections." + tableName;
            statement = connection.createStatement();
            rs = statement.executeQuery(query);

            ResultSetMetaData metaData = rs.getMetaData();
            int columnCount = metaData.getColumnCount();

            while (rs.next()) {
                for (int i = 1; i <= columnCount; i++) {
                    System.out.print(rs.getString(i) + "\t");
                }
                System.out.println();
            }
        } catch (Exception e) {
            System.out.println(e);
        }finally {
            try {
                if (rs != null) rs.close();
                if (statement != null) statement.close();
            } catch (Exception e) {
                System.out.println(e);
            }
        }
    }


    public void updateData(Connection connection, String tableName, String[] columns, Object[] values, String conditionColumn, Object conditionValue) {
        if (columns.length != values.length) {
            throw new IllegalArgumentException("Columns and values arrays' length must be the same");
        }

        PreparedStatement statement = null;
        try {
            StringBuilder query = new StringBuilder("UPDATE jdbcconnections." + tableName + " SET ");
            for (int i = 0; i < columns.length; i++) {
                query.append(columns[i]).append(" = ?");
                if (i < columns.length - 1) {
                    query.append(", ");
                }
            }
            query.append(" WHERE ").append(conditionColumn).append(" = ?");
            statement = connection.prepareStatement(query.toString());

            for (int i = 0; i < values.length; i++) {
                statement.setObject(i + 1, values[i]);
            }

            statement.setObject(values.length + 1, conditionValue);
            int affectedRows = statement.executeUpdate();

            System.out.println(affectedRows + " row(s) updated in table " + tableName);
        } catch (Exception e) {
            System.out.println(e);
        }finally {
            if (statement != null) {
                try {
                    statement.close();
                } catch (SQLException e) {
                    System.out.println("Error closing statement: " + e.getMessage());
                }
            }
        }
    }


    public void searchByName(Connection connection, String tableName, String condition, Object value) {
        PreparedStatement statement = null;
        ResultSet rs = null;
        try {
            String query = "SELECT * FROM jdbcconnections." + tableName + " WHERE " + condition + " = ?";
            statement = connection.prepareStatement(query);
            statement.setObject(1, value);
            rs = statement.executeQuery();

            ResultSetMetaData metaData = rs.getMetaData();
            int columnCount = metaData.getColumnCount();

            while (rs.next()) {
                for (int i = 1; i <= columnCount; i++) {
                    System.out.print(rs.getString(i) + "\t");
                }
                System.out.println();
            }

        } catch (Exception e) {
            System.out.println(e);
        }finally {
            try {
                if (statement != null) statement.close();
                if (rs != null) rs.close();
            } catch (SQLException e) {
                System.out.println("Closing error " + e.getMessage());
            }
        }
    }

    public void deleteDataDynamically(Connection connection, String tableName, String condition, Object value) {
        PreparedStatement statement = null;
        try {
            String query = "DELETE FROM jdbcconnections." + tableName + " WHERE " + condition + " = ?";
            statement = connection.prepareStatement(query);
            statement.setObject(1, value);
            int affectedColumns = statement.executeUpdate();

            System.out.println(affectedColumns + " row(s) deleted from table " + tableName);

        } catch (Exception e) {
            System.out.println(e);
        }finally {
            if (statement != null)
                try {
                statement.close();
            } catch (SQLException e) {
                System.out.println("Closing error " + e.getMessage());
            }
        }
    }

    public void truncateFun(Connection connection, String tableName) {
        Statement statement = null;
        try {
            String query = "TRUNCATE jdbcconnections." + tableName;
            statement = connection.createStatement();
            statement.executeUpdate(query);

            System.out.println("Table truncated: " + tableName);
        } catch (Exception e) {
            System.out.println(e);
        }finally {
            if (statement != null) {
                try {
                    statement.close();
                } catch (SQLException e) {
                    System.out.println("Closing error " + tableName);
                }
            }
        }
    }

    public void deleteTable(Connection connection, String tableName) {
        Statement statement = null;
        try {
            String query = "DROP TABLE jdbcconnections." + tableName;
            statement = connection.createStatement();
            statement.executeUpdate(query);

            System.out.println("Table deleted: " + tableName);
        } catch (Exception e) {
            System.out.println(e);
        }finally {
            if (statement != null) {
                try {
                    statement.close();
                } catch (SQLException e) {
                    System.out.println("Closing error " + tableName);
                }
            }
        }
    }


}
