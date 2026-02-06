package com.televideocom.videoteca.service;

import com.televideocom.videoteca.dto.*;
import com.televideocom.videoteca.entity.Film;
import com.televideocom.videoteca.entity.Generi;
import com.televideocom.videoteca.entity.Interprete;
import com.televideocom.videoteca.repository.FilmRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service

public class FilmServiceImpl implements FilmService {

    @Autowired
    private FilmRepository filmRepository;

    @Override
    public List<FilmTitoloAnnoDto> getFilm() {
        List<Film> film = filmRepository.findAll();
        List<FilmTitoloAnnoDto> films = film.stream()
                .map(f -> new FilmTitoloAnnoDto(f.getId(), f.getTitolo(), f.getAnno(), f.getFoto(), f.getTrama()))
                .collect(Collectors.toList());
        return films;
    }

    @Override
    public List<FilmTitoloAnnoDto> getTitoloById(Long id) {
        Optional<Film> film = filmRepository.findById(id);
        if (film.isPresent()) {
            List<FilmTitoloAnnoDto> filmDto = film.stream()
                    .map(f -> new FilmTitoloAnnoDto(f.getId(), f.getTitolo(), f.getAnno(), f.getFoto(), f.getTrama()))
                    .collect(Collectors.toList());
            return filmDto;
        }
        return null;
    }

    @Override
    public List<FilmTitoloAnnoDto> getTitoloByNome(String titolo) {
        List<Film> film = filmRepository.findByTitoloContaining(titolo);

            List<FilmTitoloAnnoDto> filmDto = film.stream()
                    .map(f -> new FilmTitoloAnnoDto(f.getId(), f.getTitolo(), f.getAnno(), f.getFoto(), f.getTrama()))
                    .collect(Collectors.toList());

      /*  if(filmDto.contains(titolo)) {
            return filmDto;
        }
       */
        return filmDto;
    }

    @Override
    public List<FilmTitoloAnnoDto> getTitoloByAnno(Integer anno) {
        List<Film> film = filmRepository.findByAnno(anno);
        List<FilmTitoloAnnoDto> filmDto = film.stream()
                .map(f -> new FilmTitoloAnnoDto(f.getId(), f.getTitolo(), f.getAnno(), f.getFoto(), f.getTrama()))
                .collect(Collectors.toList());
      /*  if(filmDto.contains(anno)) {
            return filmDto;
        }

       */
        return filmDto;
    }

    @Override
    public List<FilmTitoloAnnoGenereDto> getTitoloByGenere(String descrizione) {
        List<Film> film = filmRepository.findByGenereDescrizioneIgnoreCaseContaining(descrizione);
        List<FilmTitoloAnnoGenereDto> filmDto = film.stream()
                .map(f -> new FilmTitoloAnnoGenereDto (f.getId(), f.getTitolo(), f.getAnno(), f.getFoto(), f.getTrama(), f.getGenere()))
                .collect(Collectors.toList());
        return filmDto;
    }

    @Override
    public List<FilmTitoloAnnoGenereDto> getTitoloByIdGenere(Long id) {
        List<Film> film = filmRepository.findByGenereId(id);
        List<FilmTitoloAnnoGenereDto> filmDto = film.stream()
                .map(f -> new FilmTitoloAnnoGenereDto (f.getId(), f.getTitolo(), f.getAnno(), f.getFoto(), f.getTrama(), f.getGenere()))
                .collect(Collectors.toList());
        return filmDto;
    }

   @Override
    public List<FilmTitoloAnnoAttoreDto> getTitoloByActor(String nome, String cognome) {
        List<Film> film = filmRepository.findByActorNomeAndActorCognomeIgnoreCaseContaining(nome, cognome);
        List<FilmTitoloAnnoAttoreDto> filmDto = film.stream()
                .map(f -> new FilmTitoloAnnoAttoreDto (f.getId(), f.getTitolo(), f.getAnno(), f.getFoto(), f.getTrama(), f.getActor()))
                .collect(Collectors.toList());
        return filmDto;
    }

    @Override
    public List<FilmTitoloAnnoAttoreGenereDto> getListaTitoliCompleta() {
        List<Film> film = filmRepository.findAll();
        List<FilmTitoloAnnoAttoreGenereDto> filmDto = film.stream()
                .map(f -> new FilmTitoloAnnoAttoreGenereDto (f.getId(), f.getTitolo(), f.getAnno(), f.getFoto(), f.getTrama(), f.getActor(), f.getGenere()))
                .collect(Collectors.toList());
        return filmDto;
    }

    @Override
    public List<FilmTitoloAnnoAttoreGenereDto> getTitoloCompletoById(Long id) {
        Optional<Film> film = filmRepository.findById(id);
        List<FilmTitoloAnnoAttoreGenereDto> filmDto = film.stream()
                .map(f -> new FilmTitoloAnnoAttoreGenereDto (f.getId(), f.getTitolo(), f.getAnno(), f.getFoto(), f.getTrama(), f.getActor(), f.getGenere()))
                .collect(Collectors.toList());
        return filmDto;
    }

    @Override

    public Film save(Film film){
        filmRepository.save(film);
        return film;
    }

}
