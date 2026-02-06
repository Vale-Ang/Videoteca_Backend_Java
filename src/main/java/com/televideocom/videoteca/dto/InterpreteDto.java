package com.televideocom.videoteca.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class InterpreteDto {
    private Long id;
    private String nome;
    private String cognome;
}
