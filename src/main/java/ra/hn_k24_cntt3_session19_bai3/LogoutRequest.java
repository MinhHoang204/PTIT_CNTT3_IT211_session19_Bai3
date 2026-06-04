package ra.hn_k24_cntt3_session19_bai3;

import org.apache.tomcat.util.net.openssl.ciphers.Authentication;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import java.nio.file.attribute.UserPrincipal;

public class LogoutRequest {
    private String deviceId;

    @PostMapping("/logout")
    public ResponseEntity<?> logout(
            @RequestBody LogoutRequest request,
            Authentication authentication
    ) {

        UserPrincipal user =
                (UserPrincipal) authentication.getPrincipal();

        refreshTokenService.revokeCurrentDevice(
                user.getId(),
                request.getDeviceId()
        );
        SecurityContextHolder.clearContext();
        return ResponseEntity.ok(
                "Logout current device success"
        );
    }

    @PostMapping("/logoutAllDevices")
    public ResponseEntity<?> logoutAllDevices(
            Authentication authentication
    ) {
        UserPrincipal user =
                (UserPrincipal) authentication.getPrincipal();

        refreshTokenService.revokeAllDevices(
                user.getId()
        );

        SecurityContextHolder.clearContext();

        return ResponseEntity.ok(
                "Logout all devices success"
        );
    }
}
