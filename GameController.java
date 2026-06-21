import org.springframework.http.ResponseEntity;
import org.springframework.security.access.annotation.Secured;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/games")
public class GameController {

    // ----------------------------------------------------------------------
    // 1. @Secured đơn giản: Chỉ định thẳng Role được phép truy cập
    // Lưu ý kỹ thuật: @Secured bắt buộc phải có tiền tố "ROLE_"
    // ----------------------------------------------------------------------
    @Secured({"ROLE_GAME_MODERATOR", "ROLE_ADMIN"})
    @DeleteMapping("/{gameId}")
    public ResponseEntity<String> deleteGame(@PathVariable Long gameId) {
        return ResponseEntity.ok("Trò chơi " + gameId + " đã bị gỡ khỏi hệ thống.");
    }

    // ----------------------------------------------------------------------
    // 2. @PreAuthorize phức tạp (Sử dụng SpEL): Xóa bình luận
    // Logic: Cho phép xóa NẾU bạn là GAME_MODERATOR HOẶC bạn là tác giả của bình luận
    // ----------------------------------------------------------------------
    @PreAuthorize("hasRole('GAME_MODERATOR') or #authorUsername == authentication.name")
    @DeleteMapping("/comments/{commentId}")
    public ResponseEntity<String> deleteComment(
            @PathVariable Long commentId,
            @RequestParam String authorUsername) {

        return ResponseEntity.ok("Bình luận " + commentId + " đã được xóa thành công.");
    }
}