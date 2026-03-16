package com.banklab.rest;

import com.banklab.service.UserService;
import jakarta.enterprise.context.RequestScoped;
import jakarta.inject.Inject;
import jakarta.inject.Named;

@Named("userBean")
@RequestScoped
public class UserBean {
    @Inject
    private UserService userService;

    private String username;
    private String password;

    public UserService getUserService() {
        return userService;
    }

    public void setUserService(UserService userService) {
        this.userService = userService;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String register(){
        userService.registerUser(username, password);
        return "exito?faces-redirect=true";
    }

}
