package com.fiap.ecommerce.config;

import com.fiap.ecommerce.entity.Role;
import com.fiap.ecommerce.entity.User;
import com.fiap.ecommerce.repository.UserRepository;
import java.time.LocalDate;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class DataLoader implements CommandLineRunner {

    private final UserRepository userRepository;

    @Override
    public void run(String... args) {
        if (userRepository.count() > 0) {
            return;
        }

        userRepository.save(User.builder()
                .name("Bruce Wayne")
                .cpf("52998224725")
                .email("bruce@wayne.com")
                .password("Batman@123")
                .birthDate(LocalDate.of(1990, 2, 19))
                .rating(5)
                .role(Role.CLIENT)
                .build());

        userRepository.save(User.builder()
                .name("Wayne Suppliers")
                .cnpj("27865757000102")
                .email("supplier@wayne.com")
                .password("Fornecedor@123")
                .birthDate(LocalDate.of(1988, 8, 10))
                .rating(4)
                .role(Role.SUPPLIER)
                .build());
    }
}
