package com.expa2.escuelasEGAT.niños;

import java.util.List;

import org.springframework.stereotype.Service;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class NiñoEGATService {
    //Inyeccion de dependencias
    private final NiñoEGATRepository niñoEGATRepository;

    //Seleccionar todo
    public List <NiñoEGAT> findAll(){
        return niñoEGATRepository.findAll();
    }

    //Gurdar
    public NiñoEGAT save(NiñoEGAT entity){
        return niñoEGATRepository.save(entity);
    }
    
}
