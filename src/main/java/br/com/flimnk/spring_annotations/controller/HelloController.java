package br.com.flimnk.spring_annotations.controller;

import br.com.flimnk.spring_annotations.annotation.Log;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloController {

    @Log
    @GetMapping("/ola")
    public  ResponseEntity<String> hello(@RequestParam("name") String name){
        return ResponseEntity.ok().body("Hello " + name);
    }
}
