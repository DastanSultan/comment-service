package com.example.Comment.config;

import com.example.Comment.model.Role;
import com.example.Comment.repository.RoleRepository;
import jakarta.annotation.PostConstruct;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class DataInitializer{
    private final RoleRepository roleRepository;

    public DataInitializer(RoleRepository roleRepository){
        this.roleRepository = roleRepository;
    }

    @PostConstruct
    public void roleCreate(){
        List<String> roles = List.of("ROLE_USER", "ROLE_ADMIN");
        for (String role : roles){
            if (!roleRepository.existsByName(role)){
                roleRepository.save(new Role(role));
                System.out.println("Role addes");
            }
        }


    }
}
