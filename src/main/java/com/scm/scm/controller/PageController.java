package com.scm.scm.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;



@Controller
public class PageController {

    @RequestMapping("/home")
    public String home(Model model){
        System.out.println("home");
        model.addAttribute("name", "substring Technology");
        model.addAttribute("youtube", "priyanshuRanjan");
        model.addAttribute("link", "https://www.youtube.com/watch?v=SAqi7zmW1fY&t=4622s");
        return "home";
    }

    //about route
    @RequestMapping("/about")
    public String aboutPage(Model model) {
        model.addAttribute("isLogin", false);
        System.out.println("About page loading");
        return "about";
    }
    
    //services
    @RequestMapping("/services")
    public String servicesPage() {
        System.out.println("Services page loading");
        return "services";
    }
}
