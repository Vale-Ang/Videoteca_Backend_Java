package com.televideocom.videoteca.dto;

import com.televideocom.videoteca.entity.Generi;
import com.televideocom.videoteca.entity.Interprete;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;


@Data
@NoArgsConstructor
@AllArgsConstructor
public class FilmTitoloAnnoAttoreGenereDto {


    private Long id;
    private String titolo;
    private Integer anno;
    private String foto;
    private String trama;
    private List<Interprete> interprete;
    private Generi genere;
}
