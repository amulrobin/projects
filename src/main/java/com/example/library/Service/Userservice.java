package com.example.library.Service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.library.Database.Userrepo;
import com.example.library.Model.Athuuser;
@Service
public class Userservice {
    @Autowired
    private Userrepo userrepo;
    
    public Athuuser createuser(Athuuser athuuser) {
        return userrepo.save(athuuser);
    }
    public Athuuser getuserbyemail(String email) {
        return userrepo.findByEmail(email).orElseThrow(()-> new RuntimeException("User not found"));
    }
}
