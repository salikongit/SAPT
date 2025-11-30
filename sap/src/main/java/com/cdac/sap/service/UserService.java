package com.cdac.sap.service;

import com.cdac.sap.dto.PageResponse;
import com.cdac.sap.dto.UserDTO;
import com.cdac.sap.entities.User;
import com.cdac.sap.mapper.DtoMapper;
import com.cdac.sap.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.stream.Collectors;

@Service
public class UserService {

    @Autowired
    private UserRepository userRepository;

    public PageResponse<UserDTO> getAllUsers(int page, int size) {
        Pageable pageable = PageRequest.of(page, size);

        Page<User> userPage = userRepository.findByRoleIn(
                new User.Role[]{User.Role.TEACHER, User.Role.STUDENT},
                pageable
        );

        PageResponse<UserDTO> response = new PageResponse<>();
        response.setContent(
                userPage.getContent()
                        .stream()
                        .map(DtoMapper::toUserDto)
                        .collect(Collectors.toList())
        );
        response.setPageNumber(userPage.getNumber());
        response.setPageSize(userPage.getSize());
        response.setTotalElements(userPage.getTotalElements());
        response.setTotalPages(userPage.getTotalPages());

        return response;
    }
}
