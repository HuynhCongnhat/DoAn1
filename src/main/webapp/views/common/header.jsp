<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<!DOCTYPE html>
<html lang="vi">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
    <link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.0.0/css/all.min.css">
    
    <style>
        .navbar-custom { background-color: #0d6efd; } /* Màu xanh chủ đạo */
        .navbar-custom .nav-link, .navbar-custom .navbar-brand { color: white; }
        .navbar-custom .nav-link:hover { color: #ffc107; } /* Màu vàng khi di chuột vào */
    </style>
</head>
<body>

<nav class="navbar navbar-expand-lg navbar-custom shadow-sm">
    <div class="container">
        <a class="navbar-brand fw-bold" href="home">
            <i class="fa-solid fa-house-chimney"></i> PHONGTRO.VN
        </a>

        <button class="navbar-toggler" type="button" data-bs-toggle="collapse" data-bs-target="#navbarNav">
            <span class="navbar-toggler-icon"></span>
        </button>

        <div class="collapse navbar-collapse" id="navbarNav">
            <ul class="navbar-nav me-auto">
                <li class="nav-item">
                    <a class="nav-link active" href="home">Trang chủ</a>
                </li>
                <li class="nav-item">
                    <a class="nav-link" href="#">Tìm phòng</a>
                </li>
                <li class="nav-item">
                    <a class="nav-link" href="#">Hướng dẫn</a>
                </li>
            </ul>

            <div class="d-flex">
                <c:if test="${sessionScope.account == null}">
                    <a href="login.jsp" class="btn btn-light text-primary me-2">Đăng nhập</a>
                    <a href="register.jsp" class="btn btn-warning">Đăng ký</a>
                </c:if>

                <c:if test="${sessionScope.account != null}">
                    <div class="dropdown">
                        <a class="btn btn-outline-light dropdown-toggle" href="#" role="button" data-bs-toggle="dropdown">
                            <i class="fa-solid fa-user"></i> Xin chào, ${sessionScope.account.username}
                        </a>
                        <ul class="dropdown-menu">
                            <c:if test="${sessionScope.account.role == 'ADMIN'}">
                                <li><a class="dropdown-item" href="admin">Trang quản trị</a></li>
                            </c:if>
                            <c:if test="${sessionScope.account.role == 'LANDLORD'}">
                                <li><a class="dropdown-item" href="manage-room">Quản lý phòng</a></li>
                            </c:if>
                            <li><a class="dropdown-item" href="change-password">Đổi mật khẩu</a></li>
                            <li><hr class="dropdown-divider"></li>
                            <li><a class="dropdown-item text-danger" href="logout">Đăng xuất</a></li>
                        </ul>
                    </div>
                </c:if>
            </div>
        </div>
    </div>
</nav>