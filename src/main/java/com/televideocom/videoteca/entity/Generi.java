package com.televideocom.videoteca.entity;

import com.fasterxml.jackson.annotation.JsonBackReference;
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
@Table(name= "generi")
public class Generi {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)

    private Long id;
    @Column (name = "descrizione")
    private String descrizione;

    @ToString.Exclude
    @JsonBackReference
    @OneToMany(mappedBy = "genere")
    private List<Film> filmList;
}
