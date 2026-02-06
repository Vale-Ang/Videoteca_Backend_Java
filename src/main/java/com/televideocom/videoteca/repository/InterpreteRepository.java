package com.televideocom.videoteca.repository;

import com.televideocom.videoteca.entity.Interprete;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface InterpreteRepository extends JpaRepository<Interprete, Long> {
    List<Interprete> findAll();
    Optional<Interprete> findById(Long id);
    Optional<Interprete> findByNomeAndCognomeIs(String nome, String cognome);
    Interprete save(Interprete interprete);
}
