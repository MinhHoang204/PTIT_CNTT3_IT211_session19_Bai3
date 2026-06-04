package ra.hn_k24_cntt3_session19_bai3;

import jakarta.transaction.Transactional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.time.Instant;
import java.util.Optional;

@Repository
public interface RefreshTokenRepository
        extends JpaRepository<RefreshToken, Long> {
    Optional<RefreshToken> findByToken(String token);

    Optional<RefreshToken> findByUserIdAndDeviceId(
            Long userId,
            String deviceId
    );

    @Transactional
    void deleteByUserIdAndDeviceId(
            Long userId,
            String deviceId
    );

    @Transactional
    void deleteByUserId(Long userId);

    @Transactional
    void deleteByExpiryDateBefore(Instant now);
}