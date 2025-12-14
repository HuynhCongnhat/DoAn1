<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<jsp:include page="/views/common/header.jsp"></jsp:include>

<div class="container mt-5 mb-5">
    <div class="row justify-content-center">
        <div class="col-md-6 col-lg-5">
            <div class="card shadow">
                <div class="card-header bg-warning text-dark text-center">
                    <h4><i class="fa-solid fa-key"></i> ĐỔI MẬT KHẨU</h4>
                </div>
                <div class="card-body p-4">
                    
                    <c:if test="${mess != null}">
                        <div class="alert alert-danger text-center">${mess}</div>
                    </c:if>

                    <c:if test="${success != null}">
                        <div class="alert alert-success text-center">${success}</div>
                    </c:if>

                    <form action="change-password" method="post">
                        <div class="mb-3">
                            <label class="form-label">Mật khẩu cũ</label>
                            <input type="password" name="oldPass" class="form-control" required>
                        </div>
                        <div class="mb-3">
                            <label class="form-label">Mật khẩu mới</label>
                            <input type="password" name="newPass" class="form-control" required>
                        </div>
                        <div class="mb-3">
                            <label class="form-label">Nhập lại mật khẩu mới</label>
                            <input type="password" name="confirmPass" class="form-control" required>
                        </div>
                        
                        <div class="d-grid gap-2">
                            <button type="submit" class="btn btn-warning">Lưu thay đổi</button>
                            <a href="home" class="btn btn-light">Hủy bỏ</a>
                        </div>
                    </form>
                    
                </div>
            </div>
        </div>
    </div>
</div>

<jsp:include page="/views/common/footer.jsp"></jsp:include>