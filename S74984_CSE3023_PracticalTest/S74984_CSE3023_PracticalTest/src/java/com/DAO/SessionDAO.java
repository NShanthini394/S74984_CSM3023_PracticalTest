package com.DAO;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import com.Model.SessionBean;

public class SessionDAO {
    private String jdbcURL = "jdbc:mysql://localhost:3306/ drivesmart_db";
    private String jdbcUsername = "root";
    private String jdbcPassword = "";
    
    private static final String INSERT_SESSIONBEAN_SQL = "INSERT INTO Training_Sessions (student_name, branch_location, lesson_type, status) VALUES (?, ?, ?, ?);";
    private static final String SELECT_SESSIONBEAN_BY_ID = "SELECT session_id, student_name, branch_location, lesson_type, status FROM Training_Sessions WHERE session_id = ?;";
    private static final String SELECT_ALL_SESSIONBEAN = "SELECT * FROM Training_Sessions;";
    private static final String DELETE_SESSIONBEAN_SQL = "DELETE FROM Training_Sessions WHERE session_id = ?;";
    private static final String UPDATE_SESSIONBEAN_SQL = "UPDATE Training_Sessions SET student_name = ?, branch_location = ?, lesson_type = ?, status = ? WHERE session_id = ?;";
    
    protected Connection getConnection() {
        Connection connection = null;
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            connection = DriverManager.getConnection(jdbcURL, jdbcUsername, jdbcPassword);
        } catch (SQLException | ClassNotFoundException e) {
            e.printStackTrace();
        }
        return connection;
    }
    
    public void insertSessionBean(SessionBean sessionBean) throws SQLException {
        try (Connection connection = getConnection();
             PreparedStatement preparedStatement = connection.prepareStatement(INSERT_SESSIONBEAN_SQL)) {
            preparedStatement.setString(1, sessionBean.getStudent_name());
            preparedStatement.setString(2, sessionBean.getBranch_location());
            preparedStatement.setString(3, sessionBean.getLesson_type());
            preparedStatement.setString(4, sessionBean.getStatus());
            preparedStatement.executeUpdate();
        }
    }
    
    public SessionBean selectSessionBean(int session_id) {
        SessionBean sessionBean = null;
        try (Connection connection = getConnection();
             PreparedStatement preparedStatement = connection.prepareStatement(SELECT_SESSIONBEAN_BY_ID)) {
            preparedStatement.setInt(1, session_id);
            ResultSet rs = preparedStatement.executeQuery();
            if (rs.next()) {
                String student_name = rs.getString("student_name");
                String branch_location = rs.getString("branch_location");
                String lesson_type = rs.getString("lesson_type");
                String status = rs.getString("status");
                sessionBean = new SessionBean (session_id, student_name, branch_location, lesson_type, status);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return sessionBean;
    }
    
    public List<SessionBean> selectAllSessionBean() {
        List<SessionBean> sessionBeans = new ArrayList<>();
        try (Connection connection = getConnection();
             PreparedStatement preparedStatement = connection.prepareStatement(SELECT_ALL_SESSIONBEAN)) {
            ResultSet rs = preparedStatement.executeQuery();
            while (rs.next()) {
                int session_id = rs.getInt("session_id");
                String student_name = rs.getString("student_name");
                String branch_location = rs.getString("branch_location");
                String lesson_type = rs.getString("lesson_type");
                String status = rs.getString("status");
                sessionBeans.add(new SessionBean(session_id, student_name, branch_location, lesson_type, status));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return sessionBeans;
    }
    
    public boolean updateSessionBean(SessionBean sessionBean) throws SQLException {
        boolean rowUpdated;
        try (Connection connection = getConnection();
             PreparedStatement statement = connection.prepareStatement(UPDATE_SESSIONBEAN_SQL)) {
            statement.setString(1, sessionBean.getStudent_name());
            statement.setString(2, sessionBean.getBranch_location());
            statement.setString(3, sessionBean.getLesson_type());
            statement.setString(4, sessionBean.getStatus());
            statement.setInt(5, sessionBean.getSession_id ());
            rowUpdated = statement.executeUpdate() > 0;
        }
        return rowUpdated;
    }
    
    public boolean deleteSessionBean(int session_id) throws SQLException {
        boolean rowDeleted;
        try (Connection connection = getConnection();
             PreparedStatement statement = connection.prepareStatement(DELETE_SESSIONBEAN_SQL)) {
            statement.setInt(1, session_id);
            rowDeleted = statement.executeUpdate() > 0;
        }
        return rowDeleted;
    }
    
}
