package com.televideocom.videoteca.service;

import com.televideocom.videoteca.entity.Generi;
import com.televideocom.videoteca.entity.Interprete;
import com.televideocom.videoteca.repository.GenereRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class GeneriServiceImpl implements GeneriService {
    @Autowired
    private GenereRepository genereRepository;

    @Override
    public Generi getGenereById(Long id){
        return genereRepository.findById(id).orElse(null);

    }

    public List<Generi> getNewGenereByDescrizione(String descrizione) {
        List<Generi> genere =  genereRepository.findByDescrizioneContainingIgnoreCase(descrizione);
        return genere;
    }

    public Generi getNewGenereByGenere(Generi generi) {
        genereRepository.save(generi);
        return generi;
    }
}
