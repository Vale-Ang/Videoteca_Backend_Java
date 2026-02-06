package com.televideocom.videoteca.components;

import com.televideocom.videoteca.entity.Interprete;

import com.televideocom.videoteca.errors.BadRequestException;
import com.televideocom.videoteca.errors.NotFoundException;
import com.televideocom.videoteca.service.InterpreteService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.web.client.HttpClientErrorException;

import java.util.List;

@Component
public class InterpreteComponent {

    @Autowired
    private InterpreteService interpreteService;

    public List<Interprete> getInterprete()  {
        List<Interprete> interpreti = interpreteService.getInterprete();
        return interpreti;
    }


    public Interprete getInterpreteById(Long id) throws BadRequestException, NotFoundException {
        Interprete interprete = interpreteService.getInterpreteById(id);
        if((interprete.getNome().length() < 1 || interprete.getCognome().length() < 1)) {
            throw new NotFoundException("Interprete non fornito");
        }
        if(interprete == null) {
            throw new BadRequestException("Interprete non trovato");
        }
        return interprete;
    }

    public Interprete getInterpreteByNomeAndCognome(String nome, String cognome) throws BadRequestException, NotFoundException {
        Interprete interprete = interpreteService.getInterpreteByNomeAndCognome(nome, cognome);
        if((nome.length() < 1 || cognome.length() < 1)) {
            throw new NotFoundException("Nome e Cognome non forniti");
        }
        if(interprete == null || nome.length() < 3 || cognome.length() < 3) {
            throw new BadRequestException("Interprete non trovato");
        }
        return interprete;
    }

    public Interprete getNewInterpreteByInterprete(Interprete interprete) throws BadRequestException, NotFoundException {
        interpreteService.getNewInterpreteByInterprete(interprete);
        if(interprete.getNome().length() < 1 || interprete.getCognome().length() < 1) {
            throw new NotFoundException("Nome e Cognome non forniti");
        }
        if(interprete == null || interprete.getNome().length() < 3 || interprete.getCognome().length() < 3) {
            throw new BadRequestException("Interprete non trovato");
        }
        return interprete;
    }



}
