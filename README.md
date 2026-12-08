# Khí Công Himalaya — Android MVP

Starter project Android native sử dụng Kotlin và Jetpack Compose.

## Build trên GitHub Actions
Dự án có sẵn workflow tại `.github/workflows/build-apk.yml`. Đưa toàn bộ thư mục dự án lên GitHub, mở **Actions**, chạy workflow **Build Khí Công Himalaya APK** và tải artifact `KhiCongHimalaya-debug-apk`.

Hướng dẫn thao tác bằng điện thoại: `BUILD_APK_ON_PHONE_VI.md`.

## Build bằng Gradle cài sẵn
Yêu cầu JDK 17, Gradle 8.9 và Android SDK Platform 35:

```bash
gradle :app:assembleDebug
```

APK đầu ra: `app/build/outputs/apk/debug/app-debug.apk`.

## Phạm vi hiện tại
- Trang chủ, thư viện bài tập, chi tiết bài tập, tiến độ và hồ sơ.
- Nội dung mẫu; chưa có Firebase, đăng nhập, backend, thanh toán, quản trị web hoặc video thật.
