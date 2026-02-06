package com.televideocom.videoteca.repository;

import com.televideocom.videoteca.entity.Film;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface FilmRepositoryProva extends JpaRepository<Film, Long> {

  //  Film findById(Long id);
}
