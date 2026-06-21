import org.springframework.http.ResponseEntity;
import org.springframework.security.access.annotation.Secured;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/users")
public class UserController {

    // ----------------------------------------------------------------------
    // 1. @Secured đơn giản: Xem thống kê hệ thống
    // Chặn hoàn toàn PLAYER và GAME_MODERATOR, chỉ ADMIN mới xem được
    // ----------------------------------------------------------------------
    @Secured("ROLE_ADMIN")
    @GetMapping("/statistics")
    public ResponseEntity<String> getSystemStats() {
        return ResponseEntity.ok("Dữ liệu thống kê doanh thu và lượng người chơi Arcade...");
    }

    // ----------------------------------------------------------------------
    // 2. @PreAuthorize phức tạp (Sử dụng SpEL): Cập nhật Profile
    // Logic: Cho phép sửa NẾU bạn là ADMIN HOẶC bạn đang sửa Profile của chính bạn
    // ----------------------------------------------------------------------
    @PreAuthorize("hasRole('ADMIN') or #username == authentication.name")
    @PutMapping("/{username}/profile")
    public ResponseEntity<String> updateProfile(
            @PathVariable String username,
            @RequestBody Object profileData) {

        return ResponseEntity.ok("Thông tin cá nhân của tài khoản " + username + " đã được cập nhật.");
    }
}