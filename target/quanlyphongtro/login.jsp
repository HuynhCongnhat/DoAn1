<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<jsp:include page="/views/common/header.jsp"></jsp:include>

<div class="container mt-5 mb-5">
    <div class="row justify-content-center">
        <div class="col-md-6 col-lg-4">
            <div class="card shadow">
                <div class="card-header bg-primary text-white text-center">
                    <h4>ĐĂNG NHẬP HỆ THỐNG</h4>
                </div>
                <div class="card-body p-4">
                    
                    <c:if test="${mess != null}">
                        <div class="alert alert-danger text-center">${mess}</div>
                    </c:if>

                    <form action="login" method="post">
                        <div class="mb-3">
                            <label class="form-label">Tên đăng nhập</label>
                            <input type="text" name="user" class="form-control" placeholder="Nhập username..." required>
                        </div>
                        <div class="mb-3">
                            <label class="form-label">Mật khẩu</label>
                            <input type="password" name="pass" class="form-control" placeholder="Nhập password..." required>
                        </div>
                        <div class="d-grid gap-2">
                            <button type="submit" class="btn btn-primary btn-block">Đăng Nhập</button>
                        </div>
                    </form>
                    
                </div>
                <div class="card-footer text-center">
                    <small>Chưa có tài khoản? <a href="register.jsp">Đăng ký ngay</a></small>
                </div>
            </div>
        </div>
    </div>
</div>

<jsp:include page="/views/common/footer.jsp"></jsp:include>