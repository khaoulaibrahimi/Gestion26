package com.example.Gestion26.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.example.Gestion26.service.HomeService;
@RestController
public class HomeController {
    @Autowired
    HomeService service;
    @RequestMapping("/ch1")
    public String callM1()
    { return service.m1(); }
    @RequestMapping("/ch2")
    public String callM2()
    { return service.m2(); }
}
