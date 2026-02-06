package com.televideocom.videoteca.service;

import com.televideocom.videoteca.dto.*;
import com.televideocom.videoteca.entity.Film;
import com.televideocom.videoteca.entity.Generi;
import com.televideocom.videoteca.entity.Interprete;
import org.springframework.stereotype.Service;

import java.util.List;

public interface FilmService {
    List<FilmTitoloAnnoDto> getFilm();
    List<FilmTitoloAnnoDto> getTitoloById(Long id);
    List<FilmTitoloAnnoDto> getTitoloByNome(String titolo);
    List<FilmTitoloAnnoDto> getTitoloByAnno(Integer anno);
    List<FilmTitoloAnnoGenereDto> getTitoloByGenere(String descrizione);
    List<FilmTitoloAnnoGenereDto> getTitoloByIdGenere(Long id);
    List<FilmTitoloAnnoAttoreDto> getTitoloByActor(String nome, String cognome);
    List<FilmTitoloAnnoAttoreGenereDto> getListaTitoliCompleta();
    List<FilmTitoloAnnoAttoreGenereDto> getTitoloCompletoById(Long id);
    Film save(Film film);
}
