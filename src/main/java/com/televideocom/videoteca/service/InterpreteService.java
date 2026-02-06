package com.televideocom.videoteca.service;

import com.televideocom.videoteca.entity.Interprete;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;


public interface InterpreteService {

    List<Interprete> getInterprete() ;
    Interprete getInterpreteById(Long id);
    Interprete getInterpreteByNomeAndCognome(String nome, String cognome);
    Interprete getNewInterpreteByInterprete(Interprete interprete);
}

