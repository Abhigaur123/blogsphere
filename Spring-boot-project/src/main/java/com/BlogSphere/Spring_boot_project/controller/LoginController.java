//package com.BlogSphere.Spring_boot_project.controller;
//
//import jakarta.servlet.http.HttpServletRequest;
//import org.springframework.security.web.csrf.CsrfToken;
//import org.springframework.web.bind.annotation.GetMapping;
//import org.springframework.web.bind.annotation.RestController;
//
//@RestController
//public class LoginController {
//    @GetMapping("/sessionId")
//    public String login(HttpServletRequest http){
//        return "you are logged in "+http.getSession().getId();
//    }
//
//    @GetMapping("/getCsrf")
//    public CsrfToken getCsrfToken(HttpServletRequest request){
//        return (CsrfToken) request.getAttribute("_csrf");
//    }
//}
//