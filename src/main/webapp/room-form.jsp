<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<jsp:include page="/views/common/header.jsp"></jsp:include>

<div class="container mt-5 mb-5">
    <div class="row justify-content-center">
        <div class="col-md-8">
            <div class="card shadow">
                <div class="card-header bg-success text-white">
                    <h4>Đăng Tin Phòng Trọ Mới</h4>
                </div>
                <div class="card-body">
                    <form action="add-room" method="post" enctype="multipart/form-data">
                        <div class="mb-3">
                            <label class="form-label">Tiêu đề bài đăng (*)</label>
                            <input type="text" name="title" class="form-control" required placeholder="Ví dụ: Phòng trọ giá rẻ gần ĐH Quy Nhơn">
                        </div>

                        <div class="row">
                            <div class="col-md-6 mb-3">
                                <label class="form-label">Giá phòng (VNĐ) (*)</label>
                                <input type="number" name="price" class="form-control" required>
                            </div>
                            <div class="col-md-6 mb-3">
                                <label class="form-label">Diện tích (m2) (*)</label>
                                <input type="number" name="area" class="form-control" required>
                            </div>
                        </div>

                        <div class="mb-3">
                            <label class="form-label">Địa chỉ chi tiết (*)</label>
                            <input type="text" name="address" class="form-control" required>
                        </div>

                        <div class="mb-3">
                            <label class="form-label">Tải ảnh lên từ máy tính (*)</label>
                            <input type="file" name="imageFile" id="imageFile" class="form-control" accept="image/*" required onchange="previewImage(this)">
                            <small class="text-muted">
                                Chọn file ảnh từ máy tính của bạn (JPG, PNG, GIF). Kích thước tối đa: 5MB
                            </small>
                        </div>
                        <div class="mb-3">
                            <label class="form-label">Xem trước ảnh:</label>
                            <div id="imagePreview" style="border: 1px solid #ddd; padding: 10px; border-radius: 5px; text-align: center; min-height: 150px; display: flex; align-items: center; justify-content: center;">
                                <span class="text-muted">Chưa chọn ảnh</span>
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
                                        preview.innerHTML = '<span class="text-muted">Chưa chọn ảnh</span>';
                                    }
                                } else {
                                    preview.innerHTML = '<span class="text-muted">Chưa chọn ảnh</span>';
                                }
                            }
                        </script>

                        <div class="mb-3">
                            <label class="form-label">Mô tả chi tiết</label>
                            <textarea name="description" class="form-control" rows="5" placeholder="Mô tả về tiện ích, giờ giấc..."></textarea>
                        </div>

                        <button type="submit" class="btn btn-success w-100">Đăng Tin Ngay</button>
                    </form>
                </div>
            </div>
        </div>
    </div>
</div>

<jsp:include page="/views/common/footer.jsp"></jsp:include>