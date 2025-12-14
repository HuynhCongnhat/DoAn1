<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<jsp:include page="/views/common/header.jsp"></jsp:include>

<div class="container mt-5">
    <h2 class="text-center text-uppercase text-danger fw-bold mb-4">Trang Quản Trị Hệ Thống</h2>

    <div class="card shadow">
        <div class="card-header bg-dark text-white d-flex justify-content-between align-items-center">
            <h5 class="mb-0"><i class="fa-solid fa-users-gear"></i> Quản Lý Người Dùng</h5>
            <span class="badge bg-warning text-dark">Tổng: ${listU.size()} tài khoản</span>
        </div>
        <div class="card-body">
            <table class="table table-bordered table-striped">
                <thead>
                    <tr>
                        <th>ID</th>
                        <th>Tên đăng nhập</th>
                        <th>Họ và tên</th>
                        <th>Vai trò</th>
                        <th>Hành động</th>
                    </tr>
                </thead>
                <tbody>
                    <c:forEach items="${listU}" var="u">
                        <tr>
                            <td>${u.id}</td>
                            <td>${u.username}</td>
                            <td>${u.fullName}</td>
                            <td>
                                <c:if test="${u.role == 'ADMIN'}">
                                    <span class="badge bg-danger">Quản trị viên</span>
                                </c:if>
                                <c:if test="${u.role == 'LANDLORD'}">
                                    <span class="badge bg-success">Chủ trọ</span>
                                </c:if>
                                <c:if test="${u.role == 'RENTER'}">
                                    <span class="badge bg-secondary">Người thuê</span>
                                </c:if>
                            </td>
                            <td>
                                <c:if test="${sessionScope.account.id != u.id}">
                                    <a href="delete-user?id=${u.id}" 
                                       class="btn btn-danger btn-sm"
                                       onclick="return confirm('Bạn có chắc muốn xóa tài khoản ${u.username}?')">
                                        <i class="fa-solid fa-trash"></i> Xóa
                                    </a>
                                </c:if>
                                <c:if test="${sessionScope.account.id == u.id}">
                                    <span class="text-muted small">Đang đăng nhập</span>
                                </c:if>
                            </td>
                        </tr>
                    </c:forEach>
                </tbody>
            </table>
        </div>
    </div>
</div>

<jsp:include page="/views/common/footer.jsp"></jsp:include>