package com.pixelshipsolution.Auth_Service.controllers;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/auth")
public class simpleController {
    @GetMapping("/callController")
    public String returnString(){
        return "the calling controller off simpleController is work";
    }



}
