package com.demo.table.ServiceImpl;

import com.demo.table.entity.Users;
import com.demo.table.peload.UserDto;
import com.demo.table.repository.UserRepository;
import com.demo.table.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class UserServiceImpl implements UserService {
    @Autowired
    private UserRepository userRepository;
    @Override
    public UserDto createUser(UserDto userDto) {
        Users user= userDToEntity(userDto);
        Users savedUser=userRepository.save(user);
        return entityToUserDto(savedUser);
    }


    private  Users userDToEntity(UserDto userDto){
        Users users=new Users();
        users.setName(userDto.getName());
        users.setEmail(userDto.getEmail());
        users.setPwd(userDto.getPwd());
        return users;
    }
    private UserDto entityToUserDto(Users savedUser){
        UserDto userDto= new UserDto();
        userDto.setId(savedUser.getId());
        userDto.setEmail(savedUser.getEmail());
        userDto.setPwd(savedUser.getPwd());
        userDto.setName(savedUser.getName());
        return userDto;
    }

}
