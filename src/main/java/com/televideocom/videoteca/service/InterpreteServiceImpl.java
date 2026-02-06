package com.televideocom.videoteca.service;

import com.televideocom.videoteca.entity.Interprete;
import com.televideocom.videoteca.repository.InterpreteRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Collection;
import java.util.List;
import java.util.Optional;

@Service
public class InterpreteServiceImpl implements InterpreteService {

    @Autowired
    private InterpreteRepository interpreteRepository;

    public List<Interprete> getInterprete() {
      List<Interprete> interpreti= interpreteRepository.findAll();
       return interpreti;
    }



    @Override
    public Interprete getInterpreteById(Long id) {
        Optional<Interprete> interprete = interpreteRepository.findById(id);
        if(interprete.isPresent()) {
            return interprete.get();
        }
        return null;
    }

    @Override
    public Interprete getInterpreteByNomeAndCognome(String nome, String cognome) {
      Optional<Interprete> interprete = interpreteRepository.findByNomeAndCognomeIs( nome, cognome);
      if(interprete.isPresent()) {
          return interprete.get();
      }
      return null;
    }



    public Interprete getNewInterpreteByInterprete(Interprete interprete) {
        interpreteRepository.save(interprete);
        return interprete;
    }




}
