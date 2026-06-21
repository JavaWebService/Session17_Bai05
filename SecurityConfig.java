import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableWebSecurity
// Kích hoạt bảo mật cấp phương thức
@EnableMethodSecurity(securedEnabled = true, prePostEnabled = true)
public class SecurityConfig {

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        http
                .csrf(csrf -> csrf.disable()) // Giả định dùng JWT nên tắt CSRF
                .authorizeHttpRequests(auth -> auth
                        // API Công khai (đăng nhập, xem danh sách game)
                        .requestMatchers("/api/auth/**", "/api/public/**").permitAll()

                        // Tường thành vòng ngoài: Gom nhóm API quản trị
                        .requestMatchers("/api/admin/**").hasRole("ADMIN")

                        // Mọi API còn lại trong hệ thống đều yêu cầu phải đăng nhập
                        .anyRequest().authenticated()
                );
        return http.build();
    }
}