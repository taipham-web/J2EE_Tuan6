package webbanhang.webbanhang.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import webbanhang.webbanhang.entity.Role;

import java.util.Optional;

public interface RoleRepository extends JpaRepository<Role, Long> {
    Optional<Role> findByNameIgnoreCase(String name);
}