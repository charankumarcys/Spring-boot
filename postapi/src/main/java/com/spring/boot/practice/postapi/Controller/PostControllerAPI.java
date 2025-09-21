package com.spring.boot.practice.postapi.Controller;

import com.spring.boot.practice.postapi.Model.UserData;
import org.springframework.web.bind.annotation.*;

@RestController
public class PostControllerAPI {
    @PostMapping("displayprofile")
    public String displayprofile(){
        return "Profile displayed";
    }

    @PostMapping("v1/displayprofile")
    public String displayprofile(@RequestParam String username){
        return "Profile displayed";
    }
    @PostMapping("v2/displayprofile/{username}")
    public String displayprofile1(@PathVariable String username){
        return "Profile displayed";
    }

    @PostMapping("v3/displayprofile")
    public String displayprofile2(@RequestBody UserData userData){
        return userData.getUsername()+" and "+userData.getPassword()+" : "+userData.toString();
    }
}
