package com.televideocom.videoteca.dto;

import com.televideocom.videoteca.entity.Generi;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;


@Data
@NoArgsConstructor
@AllArgsConstructor
public class FilmTitoloAnnoGenereDto {


    private Long id;
    private String titolo;
    private Integer anno;
    private String foto;
    private String trama;
    private Generi genere;
}
