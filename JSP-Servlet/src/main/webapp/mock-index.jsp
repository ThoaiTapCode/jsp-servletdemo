<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<fmt:setLocale value="${sessionScope.appLocale}" />
<fmt:setBundle basename="i18n.messages" />
<!DOCTYPE html>
<html lang="vi">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Hệ thống quản lý sản phẩm đa ngôn ngữ - Không cần Database</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.1.3/dist/css/bootstrap.min.css" rel="stylesheet">
    <link href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.0.0/css/all.min.css" rel="stylesheet">
    <link href="css/style.css" rel="stylesheet">
    <style>
        .hero-section {
            background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
            min-height: 100vh;
            display: flex;
            align-items: center;
            color: white;
        }
        .feature-card {
            background: white;
            border-radius: 15px;
            padding: 30px;
            text-align: center;
            box-shadow: 0 10px 30px rgba(0,0,0,0.1);
            transition: transform 0.3s ease;
            margin-bottom: 30px;
        }
        .feature-card:hover {
            transform: translateY(-10px);
        }
        .feature-icon {
            font-size: 3rem;
            margin-bottom: 20px;
        }
        .btn-hero {
            padding: 15px 40px;
            font-size: 1.2rem;
            border-radius: 50px;
            transition: all 0.3s ease;
        }
        .btn-hero:hover {
            transform: translateY(-2px);
            box-shadow: 0 10px 25px rgba(0,0,0,0.2);
        }
        .no-db-badge {
            background: linear-gradient(45deg, #28a745, #20c997);
            color: white;
            padding: 10px 20px;
            border-radius: 25px;
            font-weight: bold;
            display: inline-block;
            margin-bottom: 20px;
        }
    </style>
</head>
<body>
    <!-- Hero Section -->
    <div class="hero-section">
        <div class="container">
            <div class="row align-items-center">
                <div class="col-lg-6">
                    <div class="no-db-badge">
                        <i class="fas fa-rocket me-2"></i>Không cần MySQL Database!
                    </div>
                    <h1 class="display-3 fw-bold mb-4">
                        <i class="fas fa-globe me-3"></i>
                        Hệ thống quản lý sản phẩm đa ngôn ngữ
                    </h1>
                    <p class="lead mb-5">
                        Quản lý sản phẩm với hỗ trợ đa ngôn ngữ. Dễ dàng thêm, sửa, xóa và xem chi tiết sản phẩm bằng các ngôn ngữ khác nhau. 
                        <strong>Chạy ngay lập tức mà không cần cài đặt MySQL!</strong>
                    </p>
                    <div class="d-grid gap-3 d-md-flex">
                        <a href="mock-products" class="btn btn-warning btn-hero">
                        <i class="fas fa-rocket me-2"></i>Bắt đầu ngay
                        </a>
                        <a href="#features" class="btn btn-outline-light btn-hero">
                        <i class="fas fa-info-circle me-2"></i>Tìm hiểu thêm
                        </a>
                    </div>
                </div>
                <div class="col-lg-6 text-center">
                    <i class="fas fa-boxes" style="font-size: 15rem; opacity: 0.3;"></i>
                </div>
            </div>
        </div>
    </div>

    <!-- Features Section -->
    <div class="container py-5" id="features">
        <div class="row mb-5">
            <div class="col-12 text-center">
                <h2 class="display-4 fw-bold mb-3">Tính năng nổi bật</h2>
                <p class="lead text-muted">Khám phá các tính năng mạnh mẽ của hệ thống</p>
            </div>
        </div>
        
        <div class="row">
            <div class="col-lg-4 col-md-6">
                <div class="feature-card">
                    <i class="fas fa-database-slash feature-icon text-success"></i>
                    <h3 class="fw-bold mb-3">Không cần Database</h3>
                    <p class="text-muted">
                        Chạy ngay lập tức mà không cần cài đặt MySQL. Dữ liệu được lưu trữ trong bộ nhớ (in-memory).
                    </p>
                </div>
            </div>
            
            <div class="col-lg-4 col-md-6">
                <div class="feature-card">
                    <i class="fas fa-language feature-icon text-primary"></i>
                    <h3 class="fw-bold mb-3">6 Ngôn ngữ</h3>
                    <p class="text-muted">
                        Hỗ trợ Tiếng Việt, English, Français, Deutsch, 日本語 và Español. Dễ dàng chuyển đổi giữa các ngôn ngữ.
                    </p>
                </div>
            </div>
            
            <div class="col-lg-4 col-md-6">
                <div class="feature-card">
                    <i class="fas fa-search feature-icon text-info"></i>
                    <h3 class="fw-bold mb-3">Tìm kiếm nâng cao</h3>
                    <p class="text-muted">
                        Tìm theo tên, danh mục, mô tả. Lọc theo khả năng giao hàng và khoảng giá.
                    </p>
                </div>
            </div>
            
            <div class="col-lg-4 col-md-6">
                <div class="feature-card">
                    <i class="fas fa-cogs feature-icon text-warning"></i>
                    <h3 class="fw-bold mb-3">Quản lý dễ dàng</h3>
                    <p class="text-muted">
                        Giao diện trực quan. Thêm, sửa, xóa sản phẩm nhanh chóng. Quản lý danh mục và giao hàng.
                    </p>
                </div>
            </div>
            
            <div class="col-lg-4 col-md-6">
                <div class="feature-card">
                    <i class="fas fa-mobile-alt feature-icon text-danger"></i>
                    <h3 class="fw-bold mb-3">Responsive Design</h3>
                    <p class="text-muted">
                        Trải nghiệm tốt trên desktop, tablet và mobile với Bootstrap 5.
                    </p>
                </div>
            </div>
            
            <div class="col-lg-4 col-md-6">
                <div class="feature-card">
                    <i class="fas fa-bolt feature-icon text-secondary"></i>
                    <h3 class="fw-bold mb-3">Khởi động nhanh</h3>
                    <p class="text-muted">
                        Không cần cài đặt database phức tạp. Chỉ cần deploy và chạy ngay lập tức.
                    </p>
                </div>
            </div>
        </div>
    </div>

    <!-- Statistics Section -->
    <div class="bg-light py-5">
        <div class="container">
            <div class="row text-center">
                <div class="col-lg-3 col-md-6 mb-4">
                    <i class="fas fa-language fa-3x text-primary mb-3"></i>
                    <h3 class="fw-bold">6</h3>
                    <p class="text-muted">Ngôn ngữ hỗ trợ</p>
                </div>
                <div class="col-lg-3 col-md-6 mb-4">
                    <i class="fas fa-boxes fa-3x text-success mb-3"></i>
                    <h3 class="fw-bold">5</h3>
                    <p class="text-muted">Sản phẩm mẫu</p>
                </div>
                <div class="col-lg-3 col-md-6 mb-4">
                    <i class="fas fa-tags fa-3x text-info mb-3"></i>
                    <h3 class="fw-bold">3</h3>
                    <p class="text-muted">Danh mục sản phẩm</p>
                </div>
                <div class="col-lg-3 col-md-6 mb-4">
                    <i class="fas fa-rocket fa-3x text-warning mb-3"></i>
                    <h3 class="fw-bold">0</h3>
                    <p class="text-muted">Giây cài đặt database</p>
                </div>
            </div>
        </div>
    </div>

    <!-- Demo Data Section -->
    <div class="container py-5">
        <div class="row">
            <div class="col-12 text-center mb-5">
                <h2 class="display-4 fw-bold mb-3">Dữ liệu Demo</h2>
                <p class="lead text-muted">Hệ thống đã có sẵn dữ liệu mẫu để bạn trải nghiệm</p>
            </div>
        </div>
        
        <div class="row">
            <div class="col-md-4 mb-4">
                <div class="card h-100">
                    <div class="card-body text-center">
                        <i class="fas fa-mobile-alt fa-3x text-primary mb-3"></i>
                        <h5 class="card-title">Smartphone ABC</h5>
                        <p class="card-text">Điện thoại thông minh cao cấp với đầy đủ bản dịch 6 ngôn ngữ</p>
                        <span class="badge bg-primary">Điện tử</span>
                    </div>
                </div>
            </div>
            
            <div class="col-md-4 mb-4">
                <div class="card h-100">
                    <div class="card-body text-center">
                        <i class="fas fa-tshirt fa-3x text-success mb-3"></i>
                        <h5 class="card-title">Áo thun cotton</h5>
                        <p class="card-text">Áo thun chất lượng cao với mô tả đa ngôn ngữ</p>
                        <span class="badge bg-success">Quần áo</span>
                    </div>
                </div>
            </div>
            
            <div class="col-md-4 mb-4">
                <div class="card h-100">
                    <div class="card-body text-center">
                        <i class="fas fa-laptop fa-3x text-info mb-3"></i>
                        <h5 class="card-title">Gói phần mềm Pro</h5>
                        <p class="card-text">Gói phần mềm chuyên nghiệp - dịch vụ số</p>
                        <span class="badge bg-info">Dịch vụ số</span>
                    </div>
                </div>
            </div>
        </div>
    </div>

    <!-- CTA Section -->
    <div class="py-5" style="background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);">
        <div class="container text-center text-white">
                <h2 class="display-4 fw-bold mb-4">Sẵn sàng bắt đầu?</h2>
            <p class="lead mb-5">Trải nghiệm hệ thống quản lý sản phẩm đa ngôn ngữ ngay hôm nay - Không cần cài đặt database!</p>
            <a href="mock-products" class="btn btn-warning btn-hero btn-lg">
                <i class="fas fa-arrow-right me-2"></i>Vào hệ thống ngay
            </a>
        </div>
    </div>

    <!-- Footer -->
    <footer class="bg-dark text-white py-4">
        <div class="container">
            <div class="row">
                <div class="col-md-6">
                    <h5><i class="fas fa-globe me-2"></i>Multi-Language Product System</h5>
                    <p class="text-muted">Hệ thống demo quản lý sản phẩm đa ngôn ngữ - Không cần MySQL</p>
                </div>
                <div class="col-md-6 text-end">
                    <p class="text-muted mb-0">
                        <i class="fas fa-code me-2"></i>Built with JSP, Servlet & Bootstrap 5
                    </p>
                </div>
            </div>
        </div>
    </footer>

    <!-- Bootstrap JS -->
    <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.1.3/dist/js/bootstrap.bundle.min.js"></script>
    <script src="js/main.js"></script>
</body>
</html>
