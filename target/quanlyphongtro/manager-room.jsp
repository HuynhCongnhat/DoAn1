<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions" %>
<jsp:include page="/views/common/header.jsp"></jsp:include>

<div class="container mt-5">
    <div class="d-flex justify-content-between align-items-center mb-4">
        <h2>Quản Lý Phòng Trọ Của Bạn</h2>
        <a href="add-room" class="btn btn-success"><i class="fa-solid fa-plus"></i> Đăng Phòng Mới</a>
    </div>

    <table class="table table-bordered table-hover shadow-sm">
        <thead class="table-dark">
            <tr>
                <th>Ảnh</th>
                <th>Tên phòng</th>
                <th>Giá (VNĐ)</th>
                <th>Trạng thái</th>
                <th>Hành động</th>
            </tr>
        </thead>
        <tbody>
            <c:forEach items="${listP}" var="o">
                <tr>
                    <td>${o.id}</td>
                    <td>
                        <c:choose>
                            <c:when test="${not empty o.image}">
                                <c:set var="imagePath" value="${fn:trim(o.image)}"/>
                                <c:choose>
                                    <c:when test="${fn:startsWith(imagePath, '/')}">
                                        <c:set var="imagePath" value="${pageContext.request.contextPath}${imagePath}"/>
                                    </c:when>
                                    <c:otherwise>
                                        <c:set var="imagePath" value="${pageContext.request.contextPath}/${imagePath}"/>
                                    </c:otherwise>
                                </c:choose>
                                <img src="${imagePath}" width="100" height="70" style="object-fit: cover;" onerror="this.src='${pageContext.request.contextPath}/assets/images/room1.jpg'">
                            </c:when>
                            <c:otherwise>
                                <img src="${pageContext.request.contextPath}/assets/images/room1.jpg" width="100" height="70" style="object-fit: cover;">
                            </c:otherwise>
                        </c:choose>
                    </td>
                    <td>${o.title}</td>
                    <td>${o.price}</td>
                    <td><span class="badge bg-success">Đang hiện</span></td>
                    <td>
                        <a href="update-room?id=${o.id}" class="btn btn-primary btn-sm"><i class="fa-solid fa-pen"></i> Sửa </a>
                        <a href="delete-room?id=${o.id}" class="btn btn-danger btn-sm" onclick="return confirm('Bạn có chắc chắn muốn xóa phòng trọ này không? Hành động này không thể hoàn tác!')"><i class="fa-solid fa-trash"></i> Xóa </a>
                    </td>
                </tr>
            </c:forEach>
        </tbody>
    </table>
</div>

<jsp:include page="/views/common/footer.jsp"></jsp:include>