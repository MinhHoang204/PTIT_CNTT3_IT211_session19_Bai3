1. Phân tích cơ chế Refresh Token hiện tại
   Trong hệ thống JWT thông thường, Refresh Token được lưu trong cơ sở dữ liệu thông qua Entity RefreshToken và được thao
   tác bởi RefreshTokenService cùng RefreshTokenRepository.

2. Đánh giá cơ chế Logout hiện tại trên nhiều thiết bị
Giả sử người dùng đăng nhập trên:
* Điện thoại Android
* iPhone
* Laptop
* Máy tính công ty

Hệ thống sẽ tạo ra nhiều Refresh Token khác nhau:
RefreshToken A -> Android
RefreshToken B -> iPhone
RefreshToken C -> Laptop
RefreshToken D -> Office PC

Khi người dùng logout trên Android:revokeRefreshToken(tokenA);
Kết quả:
Token A -> bị xóa
Token B -> vẫn hoạt động
Token C -> vẫn hoạt động
Token D -> vẫn hoạt động
Các phiên còn lại hoàn toàn không bị ảnh hưởng.

3. Các hạn chế hiện tại của hệ thống
Hạn chế 1: Không định danh thiết bị
Hạn chế 2: Không hỗ trợ Logout All Devices
Hạn chế 3: Không tự động dọn dẹp Refresh Token hết hạn
Hạn chế 4: Không quản lý được từng phiên đăng nhập