package com.doctorappointment.docappointment.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.doctorappointment.docappointment.entity.Users;

public interface UsersRepository extends JpaRepository<Users, Long> {
	
	Optional<Users> findByEmail(String email);

}
