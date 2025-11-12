package com.jurnalapp.jurnal.Controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class healthController {

    @GetMapping("health")
    public  String healthOk(){
        return "health ok ";
    }
}
