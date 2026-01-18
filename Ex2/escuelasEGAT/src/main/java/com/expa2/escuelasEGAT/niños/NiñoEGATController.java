package com.expa2.escuelasEGAT.niños;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import lombok.RequiredArgsConstructor;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;



@RestController
@RequestMapping("/api/niños")
@RequiredArgsConstructor
public class NiñoEGATController {
    //Inyección de dependencias
    private final NiñoEGATService niñoEGATService;

    //Consultar todos
    @GetMapping
    public List<NiñoEGAT> finalAll(){
        return niñoEGATService.findAll();

    }

    @PostMapping
    public NiñoEGAT save(@RequestBody NiñoEGAT entity){
        return niñoEGATService.save(entity);
    }
    
    
    
}
