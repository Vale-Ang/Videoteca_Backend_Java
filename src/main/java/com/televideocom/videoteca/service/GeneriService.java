package com.televideocom.videoteca.service;
import com.televideocom.videoteca.entity.Generi;

import java.util.List;

public interface GeneriService {
    Generi getGenereById(Long id);
    List<Generi> getNewGenereByDescrizione(String descrizione);
    Generi getNewGenereByGenere(Generi generi);
}
