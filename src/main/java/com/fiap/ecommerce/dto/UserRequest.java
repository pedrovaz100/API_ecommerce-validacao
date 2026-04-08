package com.fiap.ecommerce.dto;

import com.fiap.ecommerce.entity.Role;
import com.fiap.ecommerce.entity.User;
import com.fiap.ecommerce.validation.Adult;
import com.fiap.ecommerce.validation.UserRoleValidation;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import java.time.LocalDate;
import org.hibernate.validator.constraints.br.CNPJ;
import org.hibernate.validator.constraints.br.CPF;

@UserRoleValidation
public record UserRequest(
        @NotBlank(message = "O nome é obrigatório")
        String name,

        @CPF(message = "CPF inválido")
        String cpf,

        @CNPJ(message = "CNPJ inválido")
        String cnpj,

        @NotBlank(message = "O e-mail é obrigatório")
        @Email(message = "E-mail inválido")
        String email,

        @NotBlank(message = "A senha é obrigatória")
        @Size(min = 8, message = "A senha deve ter pelo menos 8 caracteres")
        String password,

        @NotNull(message = "A data de nascimento é obrigatória")
        @Adult
        LocalDate birthDate,

        @NotNull(message = "A avaliação é obrigatória")
        @Min(value = 1, message = "A avaliação mínima é 1")
        @Max(value = 5, message = "A avaliação máxima é 5")
        Integer rating,

        @NotNull(message = "O papel do usuário é obrigatório")
        Role role
) {
    public User toEntity() {
        return User.builder()
                .name(name)
                .cpf(cpf)
                .cnpj(cnpj)
                .email(email)
                .password(password)
                .birthDate(birthDate)
                .rating(rating)
                .role(role)
                .build();
    }
}
