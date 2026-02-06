package com.televideocom.videoteca.repository;

import com.televideocom.videoteca.entity.Generi;
import org.hibernate.sql.ast.tree.expression.JdbcParameter;
import org.springframework.data.jpa.repository.JpaRepository;

public interface GenereDescrizioneRepository extends JpaRepository<Generi, Long> {
    Generi findByDescrizioneContaining(String descrizione);
}
