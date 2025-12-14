<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions" %>
<jsp:include page="/views/common/header.jsp"></jsp:include>

<div class="container mt-5 mb-5">
    <div class="row justify-content-center">
        <div class="col-md-8">
            <div class="card shadow">
                <div class="card-header bg-primary text-white">
                    <h4>Cập Nhật Thông Tin Phòng</h4>
                </div>
                <div class="card-body">
                    <form action="update-room" method="post" enctype="multipart/form-data">
                        <input type="hidden" name="id" value="${room.id}">

                        <div class="mb-3">
                            <label class="form-label">Tiêu đề bài đăng (*)</label>
                            <input type="text" name="title" class="form-control" value="${room.title}" required>
                        </div>

                        <div class="row">
                            <div class="col-md-6 mb-3">
                                <label class="form-label">Giá phòng (VNĐ) (*)</label>
                                <input type="number" name="price" class="form-control" value="${room.price}" required>
                            </div>
                            <div class="col-md-6 mb-3">
                                <label class="form-label">Diện tích (m2) (*)</label>
                                <input type="number" name="area" class="form-control" value="${room.area}" required>
                            </div>
                        </div>

                        <div class="mb-3">
                            <label class="form-label">Địa chỉ chi tiết (*)</label>
                            <input type="text" name="address" class="form-control" value="${room.address}" required>
                        </div>

                        <div class="mb-3">
                            <label class="form-label">Ảnh hiện tại:</label>
                            <c:choose>
                                <c:when test="${not empty room.image}">
                                    <c:set var="currentImagePath" value="${room.image}"/>
                                    <c:choose>
                                        <c:when test="${fn:startsWith(currentImagePath, '/')}">
                                            <c:set var="currentImagePath" value="${pageContext.request.contextPath}${currentImagePath}"/>
                                        </c:when>
                                        <c:otherwise>
                                            <c:set var="currentImagePath" value="${pageContext.request.contextPath}/${currentImagePath}"/>
                                        </c:otherwise>
                                    </c:choose>
                                    <div style="border: 1px solid #ddd; padding: 10px; border-radius: 5px; text-align: center; margin-bottom: 10px;">
                                        <img src="${currentImagePath}" style="max-width: 100%; max-height: 200px; border-radius: 5px;" onerror="this.parentElement.innerHTML='<span class=\'text-danger\'>Không tìm thấy ảnh</span>'">
                                    </div>
                                </c:when>
                                <c:otherwise>
                                    <div style="border: 1px solid #ddd; padding: 10px; border-radius: 5px; text-align: center; margin-bottom: 10px;">
                                        <span class="text-muted">Chưa có ảnh</span>
                                    </div>
                                </c:otherwise>
                            </c:choose>
                        </div>
                        <div class="mb-3">
                            <label class="form-label">Tải ảnh mới lên từ máy tính (để thay đổi ảnh)</label>
                            <input type="file" name="imageFile" id="imageFile" class="form-control" accept="image/*" onchange="previewImage(this)">
                            <small class="text-muted">
                                Chọn file ảnh mới từ máy tính để thay thế ảnh hiện tại. Để trống nếu không muốn thay đổi. Kích thước tối đa: 5MB
                            </small>
                        </div>
                        <div class="mb-3">
                            <label class="form-label">Xem trước ảnh mới:</label>
                            <div id="imagePreview" style="border: 1px solid #ddd; padding: 10px; border-radius: 5px; text-align: center; min-height: 150px; display: flex; align-items: center; justify-content: center;">
                                <span class="text-muted">Chưa chọn ảnh mới</span>
                            </div>
                        </div>
                        <script>
                            function previewImage(input) {
                                const preview = document.getElementById('imagePreview');
                                
                                if (input.files && input.files[0]) {
                                    const reader = new FileReader();
                                    
                                    reader.onload = function(e) {
                                        preview.innerHTML = '<img src="' + e.target.result + '" style="max-width: 100%; max-height: 300px; border-radius: 5px;">';
                                    };
                                    
                                    reader.readAsDataURL(input.files[0]);
                                    
                                    // Kiểm tra kích thước file (5MB)
                                    if (input.files[0].size > 5 * 1024 * 1024) {
                                        alert('File ảnh quá lớn! Vui lòng chọn file nhỏ hơn 5MB.');
                                        input.value = '';
                                        preview.innerHTML = '<span class="text-muted">Chưa chọn ảnh mới</span>';
                                    }
                                } else {
                                    preview.innerHTML = '<span class="text-muted">Chưa chọn ảnh mới</span>';
                                }
                            }
                        </script>
                        

                        <div class="mb-3">
                            <label class="form-label">Mô tả chi tiết</label>
                            <textarea name="description" class="form-control" rows="5">${room.description}</textarea>
                        </div>

                        <button type="submit" class="btn btn-primary w-100">Lưu Thay Đổi</button>
                    </form>
                </div>
            </div>
        </div>
    </div>
</div>

<jsp:include page="/views/common/footer.jsp"></jsp:include>
