<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>

<!DOCTYPE html>
<html>
<head>
    <title>Training Sessions</title>
    <link rel="stylesheet" href="https://stackpath.bootstrapcdn.com/bootstrap/4.3.1/css/bootstrap.min.css">
</head>
<body>
<div class="container mt-5 col-md-5">
    <div class="card">
        <div class="card-body">
            <c:if test="${sessionBean != null}">
                <form action="update" method="post" action="BookSessionServlet">
            </c:if>
            <c:if test="${sessionBean == null}">
                <form action="insert" method="post" action="BookSessionServlet">
            </c:if>

            <h3 class="text-center">
                <c:if test="${sessionBean != null}">Edit Session</c:if>
                <c:if test="${sessionBean == null}">Add New Session</c:if>
            </h3>

            <c:if test="${sessionBean != null}">
                <input type="hidden" name="id" value="<c:out value='${sessionBean.session_id}' />" />
            </c:if>

            <div class="form-group mt-3">
                <label>Student Name</label>
                <input type="text" name="student_name" value="<c:out value='${sessionBean.student_name}' />" class="form-control" required>
            </div>

            <div class="form-group">
                <label>Branch Location</label>
                <input type="text" name="branch_location" value="<c:out value='${sessionBean.branch_location}' />" class="form-control" required>
            </div>

            <div class="form-group">
                <label>Lesson Type</label>
                <input type="text" name="lesson_type" value="<c:out value='${sessionBean.lesson_type}' />" class="form-control" required>
            </div>

            <div class="form-group">
                <label>Status</label>
                <input type="text" name="status" value="<c:out value='${sessionBean.status}' />" class="form-control" required>
            </div>

            <button type="submit" class="btn btn-success btn-block mt-4">Save Data</button>
            <a href="list" class="btn btn-secondary btn-block">Cancel</a>
            </form>
        </div>
    </div>
</div>
</body>
</html>
