package com.challenge.core.service;

import com.challenge.core.controller.dto.CreateCarDTO;
import com.challenge.core.controller.dto.CreateUserDTO;
import com.challenge.core.controller.dto.UpdateUserDTO;
import com.challenge.core.controller.dto.UserDTO;
import com.challenge.core.domain.User;
import com.challenge.core.enums.EApplicationError;
import com.challenge.core.exception.CarUsersException;
import com.challenge.core.mapper.UserMapper;
import com.challenge.core.repository.UserRepository;
import com.challenge.core.security.UserDetailsImpl;
import com.challenge.core.util.AuthUtility;
import lombok.RequiredArgsConstructor;
import org.apache.commons.lang3.StringUtils;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class UserService implements UserDetailsService {

    private final UserRepository repository;

    private final UserMapper mapper;

    private final CarService carService;

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        return repository.findByLogin(username)
                .map(UserDetailsImpl::new)
                .orElseThrow(() -> new CarUsersException(EApplicationError.INVALID_USERNAME_PASSWORD));
    }

    @Transactional(readOnly = true)
    public List<UserDTO> findAllOrdered() {
        return mapper.toDTOs(repository.findAllOrdered());
    }

    @Transactional(readOnly = true)
    public UserDTO findById(Long id) {
        return repository.findById(id)
                .map(mapper::toDTO)
                .orElseThrow(() -> new CarUsersException(EApplicationError.USER_NOT_FOUND));
    }

    @Transactional
    public void updateLastLogin(final Long id) {
        repository.updateLastLogin(id);
    }

    @Transactional
    public UserDTO create(final CreateUserDTO dto) {
        this.validate(dto);
        final User user = mapper.toEntity(dto);
        return mapper.toDTO(repository.save(user));
    }

    public void validate(final CreateUserDTO dto) {
        if (repository.existsByLoginIgnoreCase(dto.login())) {
            throw new CarUsersException(EApplicationError.LOGIN_ALREADY_EXISTS);
        }

        if (repository.existsByEmailIgnoreCase(dto.email())) {
            throw new CarUsersException(EApplicationError.EMAIL_ALREADY_EXISTS);
        }

        List<String> plates = dto.cars().stream().map(CreateCarDTO::licensePlate).toList();

        if (carService.existsByLicensePlateIn(plates)) {
            throw new CarUsersException(EApplicationError.LICENSE_PLATE_ALREADY_EXISTS);
        }
    }

    @Transactional
    public void deleteById(final Long id) {
        if (!repository.existsById(id)) {
            throw new CarUsersException(EApplicationError.USER_NOT_FOUND);
        }
        repository.deleteById(id);
    }

    @Transactional
    public UserDTO update(final Long id, final UpdateUserDTO dto) {
        User current = repository.findById(id)
                .orElseThrow(() -> new CarUsersException(EApplicationError.USER_NOT_FOUND));

        if (!StringUtils.equalsIgnoreCase(current.getLogin(), dto.login()) &&
            repository.existsByLoginIgnoreCase(dto.login())) {
            throw new CarUsersException(EApplicationError.LOGIN_ALREADY_EXISTS);
        }

        if (!StringUtils.equalsIgnoreCase(current.getEmail(), dto.email()) &&
            repository.existsByEmailIgnoreCase(dto.email())) {
            throw new CarUsersException(EApplicationError.EMAIL_ALREADY_EXISTS);
        }

        User toUpdate = mapper.fullUpdate(dto, current);

        return mapper.toDTO(repository.save(toUpdate));
    }

    @Transactional(readOnly = true)
    public UserDTO getLoggedUser() {
        UserDetailsImpl loggedUser = AuthUtility.getLoggedUser();

        User entity = repository.findById(loggedUser.getId())
                .orElseThrow(() -> new CarUsersException(EApplicationError.USER_NOT_FOUND));

        return mapper.toDTO(entity);
    }
}
