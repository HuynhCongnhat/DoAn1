<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions" %>

<jsp:include page="/views/common/header.jsp"></jsp:include>

<div class="container mt-5 mb-5">
    
    <nav aria-label="breadcrumb">
        <ol class="breadcrumb">
            <li class="breadcrumb-item"><a href="home">Trang chủ</a></li>
            <li class="breadcrumb-item active" aria-current="page">Chi tiết phòng trọ</li>
        </ol>
    </nav>

    <div class="row">
        <div class="col-md-7">
            <div class="card shadow-sm">
                <c:choose>
                    <c:when test="${not empty detail.image}">
                        <c:set var="imagePath" value="${fn:trim(detail.image)}"/>
                        <c:choose>
                            <c:when test="${fn:startsWith(imagePath, '/')}">
                                <c:set var="imagePath" value="${pageContext.request.contextPath}${imagePath}"/>
                            </c:when>
                            <c:otherwise>
                                <c:set var="imagePath" value="${pageContext.request.contextPath}/${imagePath}"/>
                            </c:otherwise>
                        </c:choose>
                        <img src="${imagePath}" class="img-fluid rounded" alt="Ảnh phòng trọ" onerror="this.src='${pageContext.request.contextPath}/assets/images/room1.jpg'">
                    </c:when>
                    <c:otherwise>
                        <img src="${pageContext.request.contextPath}/assets/images/room1.jpg" class="img-fluid rounded" alt="Ảnh mẫu">
                    </c:otherwise>
                </c:choose>
            </div>
            
            <div class="mt-4">
                <h4 class="border-bottom pb-2">Mô tả chi tiết</h4>
                <p class="mt-3" style="white-space: pre-line;">${detail.description}</p>
            </div>
        </div>

        <div class="col-md-5">
            <div class="card shadow border-0 p-4">
                <h3 class="text-primary fw-bold">${detail.title}</h3>
                
                <h2 class="text-danger mt-3 fw-bold">
                    <fmt:formatNumber value="${detail.price}" type="currency" currencySymbol=""/> VNĐ/tháng
                </h2>
                
                <ul class="list-unstyled mt-4">
                    <li class="mb-2"><i class="fa-solid fa-ruler-combined text-muted"></i> <strong>Diện tích:</strong> ${detail.area} m²</li>
                    <li class="mb-2"><i class="fa-solid fa-location-dot text-muted"></i> <strong>Địa chỉ:</strong> ${detail.address}</li>
                    <li class="mb-2"><i class="fa-solid fa-user-shield text-muted"></i> <strong>Chủ trọ:</strong> (Liên hệ để biết thêm)</li>
                    <li class="mb-2"><i class="fa-solid fa-phone text-muted"></i> <strong>Hotline:</strong> 09xxxxxxxxx</li>
                </ul>

                <hr>

                <div class="d-grid gap-2">
                    <c:if test="${sessionScope.account != null}">
                         <a href="#" class="btn btn-success btn-lg"><i class="fa-regular fa-calendar-check"></i> Đặt Phòng Ngay</a>
                    </c:if>
                    
                    <c:if test="${sessionScope.account == null}">
                        <a href="login" class="btn btn-warning btn-lg">Đăng nhập để đặt phòng</a>
                    </c:if>
                    
                    <a href="home" class="btn btn-outline-secondary">Quay lại danh sách</a>
                </div>
            </div>
        </div>
    </div>
</div>

<jsp:include page="/views/common/footer.jsp"></jsp:include>