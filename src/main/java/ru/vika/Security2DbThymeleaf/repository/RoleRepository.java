package ru.vika.Security2DbThymeleaf.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import ru.vika.Security2DbThymeleaf.entity.Role;

public interface RoleRepository extends JpaRepository<Role, Long> {

    Role findByName(String name);
}
