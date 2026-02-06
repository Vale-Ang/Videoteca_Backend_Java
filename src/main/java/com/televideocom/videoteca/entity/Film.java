package com.televideocom.videoteca.entity;

import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;

import java.util.List;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Table(name= "film")
public class Film {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "titolo")
    private String titolo;

    @Column(name = "anno")
    private Integer anno;

    @Column(name = "foto")
    private String foto;

    @Column(name = "trama")
    private String trama;

    @JsonManagedReference
    @ManyToMany
    @ToString.Exclude
    @JoinTable(name = "film_interprete", joinColumns = @JoinColumn(name = "film"), inverseJoinColumns = @JoinColumn(name = "interprete"))
    private List<Interprete> actor;

    @JsonManagedReference
    @ManyToOne
    @ToString.Exclude
    @JoinColumn(name = "genere")
    private Generi genere;



}
