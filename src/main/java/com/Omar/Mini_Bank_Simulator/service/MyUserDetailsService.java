package com.Omar.Mini_Bank_Simulator.service;
import com.Omar.Mini_Bank_Simulator.model.User;
import com.Omar.Mini_Bank_Simulator.model.UserPrinciple;
import com.Omar.Mini_Bank_Simulator.repo.UserRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
public class MyUserDetailsService implements UserDetailsService {

    @Autowired
    UserRepo userRepo;

    @Override
    public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException {

        User user = userRepo.findByEmail(email);

        if(user == null) {
            System.out.println("Not found 404");
            throw  new UsernameNotFoundException("not found 404");
        }
        return new UserPrinciple(user);
    }
}
