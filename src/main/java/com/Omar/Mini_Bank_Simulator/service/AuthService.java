package com.Omar.Mini_Bank_Simulator.service;
import com.Omar.Mini_Bank_Simulator.model.User;
import com.Omar.Mini_Bank_Simulator.model.UserPrinciple;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

@Service
public class AuthService {
    public User getCurrentUser() {
        UserPrinciple principle = (UserPrinciple) SecurityContextHolder
                                    .getContext()
                                    .getAuthentication()
                                    .getPrincipal();
        return principle.getUser();
    }
}
