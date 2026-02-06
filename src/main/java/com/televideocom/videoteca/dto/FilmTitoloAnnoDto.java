package com.televideocom.videoteca.dto;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;


@Data
@NoArgsConstructor
@AllArgsConstructor
public class FilmTitoloAnnoDto {


    private Long id;
    private String titolo;
    private Integer anno;
    private String foto;
    private String trama;
   // @Column(name = "genere")
   // private Generi genere;
}
