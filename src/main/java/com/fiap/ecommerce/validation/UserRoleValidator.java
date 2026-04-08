package com.fiap.ecommerce.validation;

import com.fiap.ecommerce.dto.UserRequest;
import com.fiap.ecommerce.entity.Role;
import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

public class UserRoleValidator implements ConstraintValidator<UserRoleValidation, UserRequest> {

    @Override
    public boolean isValid(UserRequest request, ConstraintValidatorContext context) {
        if (request == null || request.role() == null) {
            return true;
        }

        boolean valid = true;

        if (request.role() == Role.CLIENT && !hasText(request.cpf())) {
            valid = false;
            addViolation(context, "cpf", "CPF é obrigatório para clientes");
        }

        if (request.role() == Role.SUPPLIER && !hasText(request.cnpj())) {
            valid = false;
            addViolation(context, "cnpj", "CNPJ é obrigatório para fornecedores");
        }

        return valid;
    }

    private boolean hasText(String value) {
        return value != null && !value.isBlank();
    }

    private void addViolation(ConstraintValidatorContext context, String field, String message) {
        context.disableDefaultConstraintViolation();
        context.buildConstraintViolationWithTemplate(message)
                .addPropertyNode(field)
                .addConstraintViolation();
    }
}
