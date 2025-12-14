<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<jsp:include page="/views/common/header.jsp"></jsp:include>

<div class="container mt-5 mb-5">
    <div class="row justify-content-center">
        <div class="col-md-6">
            <div class="card shadow-lg border-0 rounded-lg">
                <div class="card-header bg-success text-white text-center">
                    <h3 class="font-weight-light my-2">Đăng Ký Tài Khoản</h3>
                </div>
                <div class="card-body">
                    
                    <c:if test="${mess != null}">
                        <div class="alert alert-danger">${mess}</div>
                    </c:if>

                    <form action="register" method="post">
                        <div class="form-floating mb-3">
                            <label>Tên đăng nhập (*)</label>
                            <input class="form-control" name="user" type="text" placeholder="Nhập tên đăng nhập" required />
                        </div>
                        
                        <div class="row mb-3">
                            <div class="col-md-6">
                                <div class="form-floating mb-3 mb-md-0">
                                    <label>Mật khẩu (*)</label>
                                    <input class="form-control" name="pass" type="password" placeholder="Nhập mật khẩu" required />
                                </div>
                            </div>
                            <div class="col-md-6">
                                <div class="form-floating mb-3 mb-md-0">
                                    <label>Nhập lại mật khẩu (*)</label>
                                    <input class="form-control" name="re_pass" type="password" placeholder="Xác nhận mật khẩu" required />
                                </div>
                            </div>
                        </div>

                        <div class="form-floating mb-3">
                            <label>Họ và tên (*)</label>
                            <input class="form-control" name="fullname" type="text" placeholder="Nguyễn Văn A" required />
                        </div>

                        <div class="form-floating mb-3">
                            <label>Số điện thoại</label>
                            <input class="form-control" name="phone" type="text" placeholder="09xxxxxxx" />
                        </div>

                        <div class="mb-3">
                            <label class="mb-2 fw-bold">Bạn là ai?</label>
                            <select class="form-select" name="role">
                                <option value="RENTER">Người tìm trọ</option>
                                <option value="LANDLORD">Chủ nhà trọ (Muốn đăng bài)</option>
                            </select>
                        </div>

                        <div class="d-grid mt-4 mb-0">
                            <button class="btn btn-success btn-block" type="submit">Tạo tài khoản</button>
                        </div>
                    </form>
                </div>
                <div class="card-footer text-center py-3">
                    <div class="small"><a href="login">Đã có tài khoản? Đăng nhập ngay</a></div>
                </div>
            </div>
        </div>
    </div>
</div>

<jsp:include page="/views/common/footer.jsp"></jsp:include>