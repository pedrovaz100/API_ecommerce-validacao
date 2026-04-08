package com.fiap.ecommerce.service;

import com.fiap.ecommerce.dto.UserRequest;
import com.fiap.ecommerce.entity.Role;
import com.fiap.ecommerce.entity.User;
import com.fiap.ecommerce.exception.BusinessRuleException;
import com.fiap.ecommerce.exception.ResourceNotFoundException;
import com.fiap.ecommerce.repository.UserRepository;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository userRepository;

    public List<User> findAll() {
        return userRepository.findAll();
    }

    public User findById(Long id) {
        return userRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Usuário não encontrado com id: " + id));
    }

    public User create(UserRequest request) {
        validateUniqueFields(request, null);
        User user = normalize(request.toEntity());
        return userRepository.save(user);
    }

    public User update(Long id, UserRequest request) {
        User existingUser = findById(id);
        validateUniqueFields(request, id);

        existingUser.setName(request.name());
        existingUser.setCpf(blankToNull(request.cpf()));
        existingUser.setCnpj(blankToNull(request.cnpj()));
        existingUser.setEmail(request.email().trim().toLowerCase());
        existingUser.setPassword(request.password().trim());
        existingUser.setBirthDate(request.birthDate());
        existingUser.setRating(request.rating());
        existingUser.setRole(request.role());

        return userRepository.save(existingUser);
    }

    public void delete(Long id) {
        User user = findById(id);
        userRepository.delete(user);
    }

    private User normalize(User user) {
        user.setName(user.getName().trim());
        user.setCpf(blankToNull(user.getCpf()));
        user.setCnpj(blankToNull(user.getCnpj()));
        user.setEmail(user.getEmail().trim().toLowerCase());
        user.setPassword(user.getPassword().trim());
        return user;
    }

    private void validateUniqueFields(UserRequest request, Long currentId) {
        String email = request.email().trim().toLowerCase();
        String cpf = blankToNull(request.cpf());
        String cnpj = blankToNull(request.cnpj());

        userRepository.findByEmailIgnoreCase(email)
                .filter(user -> !user.getId().equals(currentId))
                .ifPresent(user -> {
                    throw new BusinessRuleException("Já existe um usuário cadastrado com este e-mail");
                });

        if (cpf != null) {
            userRepository.findAll().stream()
                    .filter(user -> cpf.equals(user.getCpf()))
                    .filter(user -> !user.getId().equals(currentId))
                    .findFirst()
                    .ifPresent(user -> {
                        throw new BusinessRuleException("Já existe um usuário cadastrado com este CPF");
                    });
        }

        if (cnpj != null) {
            userRepository.findAll().stream()
                    .filter(user -> cnpj.equals(user.getCnpj()))
                    .filter(user -> !user.getId().equals(currentId))
                    .findFirst()
                    .ifPresent(user -> {
                        throw new BusinessRuleException("Já existe um usuário cadastrado com este CNPJ");
                    });
        }

        validateDocumentByRole(request.role(), cpf, cnpj);
    }

    private void validateDocumentByRole(Role role, String cpf, String cnpj) {
        if (role == Role.CLIENT && cnpj != null) {
            throw new BusinessRuleException("Cliente não deve possuir CNPJ");
        }

        if (role == Role.SUPPLIER && cpf != null) {
            throw new BusinessRuleException("Fornecedor não deve possuir CPF");
        }
    }

    private String blankToNull(String value) {
        if (value == null || value.isBlank()) {
            return null;
        }
        return value.trim();
    }
}
