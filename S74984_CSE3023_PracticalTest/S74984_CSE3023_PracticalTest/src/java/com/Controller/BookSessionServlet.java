package com.Controller;

import java.io.IOException;
import java.sql.SQLException;
import java.util.List;
import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import com.DAO.SessionDAO;
import com.Model.SessionBean;

@WebServlet("/")
public class BookSessionServlet extends HttpServlet {
    private SessionDAO sessionDAO;

    public void init() {
        sessionDAO = new SessionDAO();
    }

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        doGet(request, response);
    }

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String action = request.getServletPath();

        try {
            switch (action) {
                case "/new":
                    showNewForm(request, response);
                    break;
                case "/insert":
                    insertSessionBean(request, response);
                    break;
                case "/delete":
                    deleteSessionBean(request, response);
                    break;
                case "/edit":
                    showEditForm(request, response);
                    break;
                case "/update":
                    updateSessionBean(request, response);
                    break;
                default:
                    listSessionBean(request, response);
                    break;
            }
        } catch (SQLException ex) {
            throw new ServletException(ex);
        }
    }
        
    private void listSessionBean(HttpServletRequest request, HttpServletResponse response)
            throws SQLException, IOException, ServletException {
        List<SessionBean> list = SessionDAO.selectAllSessionBean();
        request.setAttribute("sessionList", list);
        RequestDispatcher dispatcher = request.getRequestDispatcher("schedule.jsp");
        dispatcher.forward(request, response);
    }
    
    private void showNewForm(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        RequestDispatcher dispatcher = request.getRequestDispatcher("book_session.jsp");
        dispatcher.forward(request, response);
    }
    
    private void showEditForm(HttpServletRequest request, HttpServletResponse response)
            throws SQLException, ServletException, IOException {
        int session_id = Integer.parseInt(request.getParameter("session_id"));
        SessionBean existingSession = SessionDAO.selectSessionBean(session_id);
        RequestDispatcher dispatcher = request.getRequestDispatcher("book_session.jsp");
        request.setAttribute("car", existingSession);
        dispatcher.forward(request, response);
    }
    
    private void insertSessionBean(HttpServletRequest request, HttpServletResponse response)
            throws SQLException, IOException {
        String student_name = request.getParameter("student_name");
        String branch_location = request.getParameter("branch_location");
        String lesson_type = request.getParameter("lesson_type");
        String status = request.getParameter("status");
        
        SessionBean newSession = new SessionBean(student_name, branch_location, lesson_type, status);
        SessionDAO.insertSessionBean(newSession);
        response.sendRedirect("list");
    }
    
    private void updateSessionBean(HttpServletRequest request, HttpServletResponse response)
            throws SQLException, IOException {
        int session_id = Integer.parseInt(request.getParameter("session_id"));
        String student_name = request.getParameter("student_name");
        String model = request.getParameter("model");
        String lesson_type = request.getParameter("lesson_type");
        String status = request.getParameter("status");

        SessionBean sessionBean = new SessionBean(session_id, student_name, model, lesson_type, status);
        SessionDAO.updateSessionBean(sessionBean);
        response.sendRedirect("list");
    }
    
    private void deleteSessionBean(HttpServletRequest request, HttpServletResponse response)
            throws SQLException, IOException {
        int session_id = Integer.parseInt(request.getParameter("session_id"));
        SessionDAO.deleteSessionBean(session_id);
        response.sendRedirect("list");
    }
        
}