package com.scm.controllers;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
public class PageController {

  @RequestMapping("/home")
  public String home(Model model) {
    model.addAttribute("name","Substring Technologies");
    model.addAttribute("YoutubeChannel","Ansh Beast");
    model.addAttribute("GithubRepository","https://github.com/kunal-kushwaha/DSA-Bootcamp-Java/blob/main/assignments/05-arrays.md");

    System.out.println("Home page Handler");
    return "home";
  }

  //about route 
  @RequestMapping("/about")
  public String about() {
    System.out.println("About page Handler");
    return "about";
  }
  //services 
  @RequestMapping("/services")
  public String services() {
    System.out.println("Services page Handler");
    return "services";
  }



}
