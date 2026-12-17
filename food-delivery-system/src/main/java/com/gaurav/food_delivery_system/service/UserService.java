package com.gaurav.food_delivery_system.service;

import org.springframework.security.crypto.password.PasswordEncoder;
import com.gaurav.food_delivery_system.dto.request.UserRequestDto;
import com.gaurav.food_delivery_system.dto.responce.UserResponceDto;
import com.gaurav.food_delivery_system.entity.User;
import com.gaurav.food_delivery_system.enums.Role;
import com.gaurav.food_delivery_system.exception.ResourceAlreadyExistsException;
import com.gaurav.food_delivery_system.exception.ResourceNotFoundException;
import com.gaurav.food_delivery_system.repository.UserRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class UserService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public UserService(UserRepository userRepository,
                       PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }


    @Transactional
    public UserResponceDto createUser(UserRequestDto userRequestDto)
    {
        User user = mapToUser(userRequestDto);

        user.setRole(Role.CUSTOMER);

        user.setPassword(
                passwordEncoder.encode(userRequestDto.getPassword())
        );

        User saveUser = userRepository.save(user);

        return mapToResponce(saveUser);
    }

    public UserResponceDto getUserById(Long id)
    {
        User user = userRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("User not found with id : " + id));

        return mapToResponce(user);
    }
    public List<UserResponceDto> getAllUsers()
    {
        List<User> users = userRepository.findAll();

        List<UserResponceDto> response = new ArrayList<>();

        for(User user : users)
        {
            response.add(mapToResponce(user));
        }

        return response;
    }
    @Transactional
    public UserResponceDto updateUser(Long id, UserRequestDto requestDto)
    {
        User user = userRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("User not found with id : " + id));

        if(!user.getEmail().equals(requestDto.getEmail()) &&
                userRepository.existsByEmail(requestDto.getEmail()))
        {
            throw new ResourceAlreadyExistsException("Email already exists");
        }

        if(!user.getPhone().equals(requestDto.getPhone()) &&
                userRepository.existsByPhone(requestDto.getPhone()))
        {
            throw new ResourceAlreadyExistsException("Phone number already exists");
        }

        user.setName(requestDto.getName());
        user.setEmail(requestDto.getEmail());
        user.setPhone(requestDto.getPhone());

        // Later
        // user.setPassword(passwordEncoder.encode(requestDto.getPassword()));

        user.setPassword(requestDto.getPassword());

        User updatedUser = userRepository.save(user);

        return mapToResponce(updatedUser);
    }

    @Transactional
    public void deleteUser(Long id)
    {
        User user = userRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("User not found with id : " + id));

        user.setIsDeleted(true);

        userRepository.save(user);
    }

    public User mapToUser(UserRequestDto userRequestDto)
    {
        User user=new User();
        user.setName(userRequestDto.getName());
        user.setEmail(userRequestDto.getEmail());
//        user.setPassword(userRequestDto.getPassword());
        user.setPhone(userRequestDto.getPhone());
//        user.setRole(user.getRole());
        return user;
    }
    public UserResponceDto mapToResponce(User user)
    {
        UserResponceDto userResponceDto=new UserResponceDto();
        userResponceDto.setId(user.getId());
        userResponceDto.setName(user.getName());
        userResponceDto.setEmail(user.getEmail());
        userResponceDto.setPhone(user.getPhone());
        userResponceDto.setRole(user.getRole());
        return userResponceDto;
    }

}
