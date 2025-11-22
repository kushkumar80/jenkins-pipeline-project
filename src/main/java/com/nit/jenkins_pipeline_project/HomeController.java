package com.nit.jenkins_pipeline_project;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HomeController {

    @RequestMapping("/test")
    public String test(){
        return "This is the testing of pipeline";
    }
}
