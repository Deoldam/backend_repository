package io.msmsm0320.deoldam.user.dao;

import io.msmsm0320.deoldam.user.entity.User;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User, Long> {

    boolean existsByEmail(@NotBlank @Email String email);

    boolean existsByNickname(@NotBlank @Size(max = 20) String nickname);
}
