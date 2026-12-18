package com.example.SpringSecurity.repo;

import com.example.SpringSecurity.model.Users;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface UserDetailsRepo extends JpaRepository<Users,Long> {
    Users getByUserName(String userName);
    //Optional<Users> findByUserName(String userName);
}
