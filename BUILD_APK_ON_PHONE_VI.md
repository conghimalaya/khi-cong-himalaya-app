# Tạo APK Khí Công Himalaya chỉ bằng điện thoại Android

## Cách làm
1. Tải và giải nén ZIP này trên điện thoại bằng Files hoặc ZArchiver.
2. Đăng nhập GitHub trên Chrome và tạo một repository mới, ví dụ `khi-cong-himalaya-app`.
3. Mở repository trên GitHub bằng Chrome. Chọn **Add file → Upload files**.
4. Tải lên toàn bộ nội dung bên trong thư mục `KhiCongHimalaya_MVP` đã giải nén. Phải giữ nguyên cấu trúc thư mục, đặc biệt là `.github/workflows/build-apk.yml` (nếu không thấy thư mục `.github`, bật hiển thị tệp ẩn hoặc dùng trình quản lý tệp khác).
5. Commit các tệp lên nhánh `main`.
6. Mở tab **Actions** của repository. Chọn workflow **Build Khí Công Himalaya APK** → **Run workflow** → **Run workflow**.
7. Chờ workflow chạy xong màu xanh. Mở lần chạy đó, kéo xuống **Artifacts**, tải `KhiCongHimalaya-debug-apk`.
8. Giải nén file artifact vừa tải để lấy `app-debug.apk`, chạm vào APK và chọn cài đặt. Nếu Android hỏi, cho phép Chrome hoặc ứng dụng Files **Install unknown apps**.

## Lưu ý
- Đây là APK debug để cài thử trực tiếp, không phải bản phát hành Google Play.
- Đây là bộ khung MVP hiện tại: dữ liệu bài tập mẫu, chưa kết nối Firebase, chưa có trang quản trị và chưa gắn video YouTube thật.
- APK chỉ được tạo sau khi GitHub Actions build thành công. Nếu build báo lỗi, mở log bước màu đỏ và gửi ảnh lỗi để xử lý.
- Không chia sẻ mật khẩu GitHub, mã xác thực hoặc khóa ký ứng dụng cho bất kỳ ai.
