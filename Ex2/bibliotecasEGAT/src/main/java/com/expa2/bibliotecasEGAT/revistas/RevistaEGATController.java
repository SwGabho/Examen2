package com.expa2.bibliotecasEGAT.revistas;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import lombok.RequiredArgsConstructor;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;



@RestController
@RequestMapping("/api/revistas")
@RequiredArgsConstructor
public class RevistaEGATController {
    //Inyección de dependencias
    private final RevistaEGATService revistaEGATService;

    //Consultar todos
    @GetMapping
    public List<RevistasEGAT> findAll(){
        return revistaEGATService.findAll();

    }

    @PostMapping
    public RevistasEGAT save(@RequestBody RevistasEGAT entity){
        return revistaEGATService.save(entity);
    }  
    
}
