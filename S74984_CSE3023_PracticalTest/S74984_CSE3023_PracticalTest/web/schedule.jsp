<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>

<!DOCTYPE html>
<html>
<head>
    <title>Training Sessions</title>
    <link rel="stylesheet" href="https://stackpath.bootstrapcdn.com/bootstrap/4.3.1/css/bootstrap.min.css">
</head>
<body>
<div class="container mt-5">
    <h3 class="text-center">List of Training Sessions</h3>
    <hr>
    <div class="text-left mb-3">
        <a href="<%=request.getContextPath()%>/new" class="btn btn-success">Add New Session</a>
    </div>
    <table class="table table-bordered table-striped">
        <thead class="thead-dark">
            <tr>
                <th>Session ID</th>
                <th>Student Name</th>
                <th>Branch Location</th>
                <th>Lesson Type</th>
                <th>Status</th>
            </tr>
        </thead>
        <tbody>
            <c:forEach var="sessionBean" items="${listSessionBean}">
                <tr>
                    <td><c:out value="${sessionBean.session_id}" /></td>
                    <td><c:out value="${sessionBean.student_name}" /></td>
                    <td><c:out value="${sessionBean.branch_location}" /></td>
                    <td><c:out value="${sessionBean.lesson_type}" /></td>
                    <td><c:out value="${sessionBean.status}" /></td>
                    <td>
                        <a href="edit?id=<c:out value='${sessionBean.session_id}' />" class="btn btn-sm btn-primary">Edit</a>
                        <a href="delete?id=<c:out value='${sessionBean.session_id}' />" class="btn btn-sm btn-danger">Delete</a>
                    </td>
                </tr>
            </c:forEach>
        </tbody>
    </table>
</div>
</body>
</html>