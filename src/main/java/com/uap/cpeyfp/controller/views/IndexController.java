package com.uap.cpeyfp.controller.views;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class IndexController {

    @GetMapping("/docs")
    public String redirigirApi() {
        return "redirect:/doc/api/swagger-ui.html";
    }
}
