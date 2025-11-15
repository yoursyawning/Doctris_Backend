package com.doctorappointment.docappointment.Service;

import com.doctorappointment.docappointment.bean.LoginRequest;
import com.doctorappointment.docappointment.bean.RegisterRequest;
import com.doctorappointment.docappointment.bean.UserRequest;


import java.util.List;

public interface UserService {
    
	UserRequest registerUser(RegisterRequest registerDTO);
    
	UserRequest loginUser(LoginRequest loginDTO);
    
	UserRequest getUserById(Long id);
    
	UserRequest getUserByEmail(String email);
    
    List<UserRequest> getAllUsers();
    
    UserRequest updateUser(Long id, UserRequest userDTO);
    
    void deleteUser(Long id);
    
    boolean existsByEmail(String email);
}