package com.goodwill.useractivity;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class UserDetailService {

    @Autowired
    private UserDetailRepository userDetailRepository;

    public UserInfo authenticateUser(String email, String password) {
        Optional<UserDetail> userDetail = userDetailRepository.findByEmail(email);
        if(userDetail.isPresent() && userDetail.get().getPassword().equals(password)) {
            return new UserInfo(userDetail.get().getEmail(), "USER");
        }
        return null;
    }

    public void registerUserDetail(String firstName, String lastName, String email, String password) {
        userDetailRepository.findByEmail(email).ifPresentOrElse(userDetail -> {
            userDetail.setFirstname(firstName);
            userDetail.setLastname(lastName);
            userDetailRepository.save(userDetail);
        }, () -> {
            UserDetail userDetail = new UserDetail();
            userDetail.setEmail(email);
            userDetail.setFirstname(firstName);
            userDetail.setLastname(lastName);
            userDetail.setPassword(password);
            userDetailRepository.save(userDetail);
        });
    }
}
