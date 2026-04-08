package com.fiap.ecommerce.repository;

import com.fiap.ecommerce.entity.User;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User, Long> {
    boolean existsByEmailIgnoreCase(String email);
    boolean existsByCpf(String cpf);
    boolean existsByCnpj(String cnpj);
    Optional<User> findByEmailIgnoreCase(String email);
}
