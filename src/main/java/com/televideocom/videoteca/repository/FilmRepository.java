package com.televideocom.videoteca.repository;

import com.televideocom.videoteca.dto.FilmTitoloAnnoAttoreDto;
import com.televideocom.videoteca.dto.FilmTitoloAnnoDto;
import com.televideocom.videoteca.dto.FilmTitoloAnnoGenereDto;
import com.televideocom.videoteca.entity.Film;
import com.televideocom.videoteca.entity.Generi;
import com.televideocom.videoteca.entity.Interprete;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.awt.*;
import java.util.List;
import java.util.Optional;
@Transactional(readOnly = true)
@Repository
public interface FilmRepository extends JpaRepository<Film, Long> {
    List<Film>  findAll();
    Optional<Film> findById(Long id);
    List<Film> findByTitoloContaining(String titolo);
    List<Film> findByAnno(Integer anno);
    List<Film> findByGenereDescrizioneIgnoreCaseContaining(String descrizione);
    List<Film> findByGenereId(Long id);
    List<Film> findByActorNomeAndActorCognomeIgnoreCaseContaining(String nome, String cognome);
    @Transactional
    Film save(Film film);
}
