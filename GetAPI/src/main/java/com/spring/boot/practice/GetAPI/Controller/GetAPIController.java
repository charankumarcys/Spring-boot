package com.spring.boot.practice.GetAPI.Controller;

import org.springframework.web.bind.annotation.*;

@RestController
public class GetAPIController {

    @GetMapping("display profile")
    public String displayprofile(@RequestParam String username){
        return "Profile is displayed";
    }

    @GetMapping("v1/displayprofile/{username}")
    public String displayprofile1(@PathVariable String username){
        return "Profile is fetch and displayed";
    }
}
