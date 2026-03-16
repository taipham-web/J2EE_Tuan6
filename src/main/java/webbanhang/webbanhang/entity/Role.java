package webbanhang.webbanhang.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.PrePersist;
import jakarta.persistence.PreUpdate;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Locale;

@Entity
@Table(name = "roles")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Role {

    public static final String PREFIX = "ROLE_";
    public static final String ROLE_USER = "ROLE_USER";
    public static final String ROLE_ADMIN = "ROLE_ADMIN";

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "name", nullable = false, unique = true, length = 30)
    private String name;

    @PrePersist
    @PreUpdate
    public void normalizeName() {
        if (name == null) {
            return;
        }
        String normalized = name.trim().toUpperCase(Locale.ROOT);
        if (!normalized.startsWith(PREFIX)) {
            normalized = PREFIX + normalized;
        }
        name = normalized;
    }

    public boolean isAdmin() {
        return ROLE_ADMIN.equalsIgnoreCase(name);
    }
}