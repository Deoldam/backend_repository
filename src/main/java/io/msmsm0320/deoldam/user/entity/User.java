package io.msmsm0320.deoldam.user.entity;
import io.msmsm0320.deoldam.common.base.BaseEntity;
import io.msmsm0320.deoldam.user.entity.role.UserRole;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "user")
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@AllArgsConstructor
@Builder
public class User extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 50)
    private String email;

    @Column(nullable = false, length = 50)
    private String password;

    @Column(nullable = false, length = 20)
    private String name;

    @Column(nullable = false, length = 20)
    private String nickname;

    @Column(nullable = false, length = 30)
    private String phone;

    @Column(nullable = false, length = 20)
    private UserRole role;

    @Column(nullable = false)
    private Integer trustScore;

    @Column(nullable = false)
    private Long point;

    @Column(nullable = false, length = 20)
    private String status;
}
