package com.expa2.bibliotecasEGAT.revistas;

import java.util.List;

import org.springframework.stereotype.Service;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class RevistaEGATService {
    private final RevistaEGATRepository revistaEGATRepository;

    public List <RevistasEGAT> findAll(){
        return revistaEGATRepository.findAll();

    }

    public RevistasEGAT save(RevistasEGAT entity){
        return revistaEGATRepository.save(entity);
    }
    
}
