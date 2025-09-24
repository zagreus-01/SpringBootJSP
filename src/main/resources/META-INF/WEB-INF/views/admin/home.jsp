<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>

<div class="container mt-5">
    <div class="d-flex justify-content-between align-items-center mb-3">
        <h2 class="fw-bold">Danh sách Category (Admin)</h2>

        <!-- Form tìm kiếm -->
        <form class="d-flex" method="get" action="${pageContext.request.contextPath}/admin/category/list">
            <input class="form-control me-2" type="search" name="keyword" placeholder="Tìm theo tên"
                   value="${keyword}">
            <button class="btn btn-outline-success" type="submit">Search</button>
        </form>

        <!-- Nút mở modal thêm -->
        <button class="btn btn-primary" data-bs-toggle="modal" data-bs-target="#addModal">
            + Thêm Category
        </button>
    </div>

    <!-- Nếu không có dữ liệu -->
    <c:if test="${empty categories}">
        <div class="alert alert-warning text-center">Không có Category nào.</div>
    </c:if>

    <!-- Bảng dữ liệu -->
    <c:if test="${not empty categories}">
        <table class="table table-bordered table-hover bg-white shadow-sm">
            <thead class="table-dark text-center">
                <tr>
                    <th>ID</th>
                    <th>Tên</th>
                    <th>Ảnh</th>
                    <th>Trạng thái</th>
                    <th>Tác giả</th>
                    <th>Hành động</th>
                </tr>
            </thead>
            <tbody>
            <c:forEach var="c" items="${categories}">
                <tr class="align-middle text-center">
                    <td>${c.id}</td>
                    <td>${c.name}</td>
                    <td>
                        <c:if test="${not empty c.img}">
                            <img src="${pageContext.request.contextPath}/image/${c.img}" class="img-thumbnail" width="70">
                        </c:if>
                    </td>
                    <td>
                        <span class="badge ${c.status ? 'bg-success' : 'bg-secondary'}">
                            ${c.status ? 'Active' : 'Inactive'}
                        </span>
                    </td>
                    <td>${c.user != null ? c.user.fullname : '---'}</td>
                    <td>
                        <!-- Xem -->
                        <button class="btn btn-sm btn-info"
                                data-bs-toggle="modal"
                                data-bs-target="#viewModal${c.id}">Xem</button>

                        <!-- Sửa -->
                        <button class="btn btn-sm btn-warning"
                                data-bs-toggle="modal"
                                data-bs-target="#editModal${c.id}">Sửa</button>

                        <!-- Xóa -->
                        <a href="${pageContext.request.contextPath}/admin/category/delete?id=${c.id}"
                           class="btn btn-sm btn-danger"
                           onclick="return confirm('Bạn có chắc muốn xóa?')">Xóa</a>
                    </td>
                </tr>

                <!-- Modal View -->
                <div class="modal fade" id="viewModal${c.id}" tabindex="-1">
                    <div class="modal-dialog modal-lg">
                        <div class="modal-content">
                            <div class="modal-header bg-info text-white">
                                <h5 class="modal-title">Chi tiết Category</h5>
                                <button type="button" class="btn-close" data-bs-dismiss="modal"></button>
                            </div>
                            <div class="modal-body">
                                <p><strong>ID:</strong> ${c.id}</p>
                                <p><strong>Tên:</strong> ${c.name}</p>
                                <p><strong>Ảnh:</strong><br>
                                    <img src="${pageContext.request.contextPath}/image/${c.img}" width="150">
                                </p>
                                <p><strong>Trạng thái:</strong>
                                    ${c.status ? "Active" : "Inactive"}
                                </p>
                                <p><strong>Tác giả:</strong>
                                    ${c.user != null ? c.user.fullname : '---'}
                                </p>
                            </div>
                        </div>
                    </div>
                </div>

                <!-- Modal Edit -->
                <div class="modal fade" id="editModal${c.id}" tabindex="-1">
                    <div class="modal-dialog">
                        <div class="modal-content">
                            <form action="${pageContext.request.contextPath}/admin/category/save" method="post" enctype="multipart/form-data">
                                <div class="modal-header bg-warning">
                                    <h5 class="modal-title">Sửa Category</h5>
                                    <button type="button" class="btn-close" data-bs-dismiss="modal"></button>
                                </div>
                                <div class="modal-body">
                                    <input type="hidden" name="id" value="${c.id}">
                                    <div class="mb-3">
                                        <label class="form-label">Tên</label>
                                        <input type="text" class="form-control" name="name" value="${c.name}" required>
                                    </div>
                                    <div class="mb-3">
                                        <label class="form-label">Ảnh mới</label>
                                        <input type="file" class="form-control" name="imgFile">
                                        <c:if test="${not empty c.img}">
                                            <img src="${pageContext.request.contextPath}/image/${c.img}" width="100" class="mt-2">
                                        </c:if>
                                    </div>
                                    <div class="form-check">
                                        <input type="checkbox" class="form-check-input" name="status" ${c.status ? "checked" : ""}>
                                        <label class="form-check-label">Active</label>
                                    </div>
                                </div>
                                <div class="modal-footer">
                                    <button type="submit" class="btn btn-success">Lưu</button>
                                    <button type="button" class="btn btn-secondary" data-bs-dismiss="modal">Đóng</button>
                                </div>
                            </form>
                        </div>
                    </div>
                </div>
            </c:forEach>
            </tbody>
        </table>
    </c:if>

    <!-- Phân trang -->
    <c:if test="${totalPages > 1}">
        <nav>
            <ul class="pagination">
                <c:forEach var="i" begin="0" end="${totalPages-1}">
                    <li class="page-item ${i == currentPage ? 'active' : ''}">
                        <a class="page-link" href="?page=${i}&size=5&keyword=${keyword}">${i+1}</a>
                    </li>
                </c:forEach>
            </ul>
        </nav>
    </c:if>
</div>

<!-- Modal Add -->
<div class="modal fade" id="addModal" tabindex="-1">
    <div class="modal-dialog">
        <div class="modal-content">
            <form action="${pageContext.request.contextPath}/admin/category/save" method="post" enctype="multipart/form-data">
                <div class="modal-header bg-primary text-white">
                    <h5 class="modal-title">Thêm Category</h5>
                    <button type="button" class="btn-close" data-bs-dismiss="modal"></button>
                </div>
                <div class="modal-body">
                    <div class="mb-3">
                        <label class="form-label">Tên</label>
                        <input type="text" class="form-control" name="name" required>
                    </div>
                    <div class="mb-3">
                        <label class="form-label">Ảnh</label>
                        <input type="file" class="form-control" name="imgFile">
                    </div>
                    <div class="form-check">
                        <input type="checkbox" class="form-check-input" name="status" checked>
                        <label class="form-check-label">Active</label>
                    </div>
                </div>
                <div class="modal-footer">
                    <button type="submit" class="btn btn-primary">Thêm</button>
                    <button type="button" class="btn btn-secondary" data-bs-dismiss="modal">Đóng</button>
                </div>
            </form>
        </div>
    </div>
</div>
