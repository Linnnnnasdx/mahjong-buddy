package com.mahjongbuddy.config;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class SpaForwardController {

    @GetMapping({
            "/",
            "/auth/{path:[^\\.]*}",
            "/tables",
            "/tables/{path:[^\\.]*}",
            "/tables/{id:[^\\.]*}/{sub:[^\\.]*}",
            "/profile",
            "/profile/{path:[^\\.]*}",
            "/notifications",
            "/offline"
    })
    public String forward() {
        return "forward:/index.html";
    }
}
