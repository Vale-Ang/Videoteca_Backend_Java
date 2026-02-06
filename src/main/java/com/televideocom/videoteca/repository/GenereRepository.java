package com.televideocom.videoteca.repository;

import com.televideocom.videoteca.entity.Generi;
import com.televideocom.videoteca.entity.Interprete;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface GenereRepository extends JpaRepository<Generi, Long> {
    List<Generi> findByDescrizioneContainingIgnoreCase(String descrizione);
    Generi save(Generi generi);


}
