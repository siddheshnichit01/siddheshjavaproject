package com.siddhesh.SpringBootWeb1;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
@Controller
public class AlienController {
    @GetMapping("/")
    public String home() {

        return "index.html";
    }
    @GetMapping("a")
    public String Addalien( @ModelAttribute Alien alien)
    {
//        Alien alien = new Alien();
//        alien.setAid(id);
//        alien.setAname(name);
//        mv.addObject("alien" , alien);
//        mv.setViewName("result");
//        return mv;
        return "result.html";
    }
}
