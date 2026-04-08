package com.fiap.ecommerce.validation;

import jakarta.validation.Constraint;
import jakarta.validation.Payload;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

@Target(ElementType.TYPE)
@Retention(RetentionPolicy.RUNTIME)
@Constraint(validatedBy = UserRoleValidator.class)
public @interface UserRoleValidation {
    String message() default "Documento incompatível com o tipo do usuário";
    Class<?>[] groups() default {};
    Class<? extends Payload>[] payload() default {};
}
