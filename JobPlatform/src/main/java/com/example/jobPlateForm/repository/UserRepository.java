package com.example.jobPlateForm.repository;

import java.util.Optional;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.example.jobPlateForm.entity.User;


@Repository
public interface UserRepository extends JpaRepository<User, Integer> {

	boolean existsByEmail(String email);

	boolean existsByMobileNumber(long mobileNumber);

    Optional<User> findByEmail(String email);

  

    boolean existsByMobileNumberAndUserIdNot(
            long mobileNumber,
            int userId
    );

    Page<User> findByRole(String role, Pageable pageable);
}
