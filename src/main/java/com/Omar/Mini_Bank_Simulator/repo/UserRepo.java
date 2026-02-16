package com.Omar.Mini_Bank_Simulator.repo;
import com.Omar.Mini_Bank_Simulator.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UserRepo extends JpaRepository<User, Integer> {
    User findByEmail (String email);
}
