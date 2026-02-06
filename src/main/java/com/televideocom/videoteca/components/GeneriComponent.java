package com.televideocom.videoteca.components;

import com.televideocom.videoteca.entity.Generi;
import com.televideocom.videoteca.entity.Interprete;
import com.televideocom.videoteca.errors.BadRequestException;
import com.televideocom.videoteca.errors.NotFoundException;
import com.televideocom.videoteca.service.GeneriService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class GeneriComponent {

    @Autowired
    GeneriService generiService;

    public List<Generi> getNewGenereByDescrizione(String descrizione) throws BadRequestException, NotFoundException {
        List<Generi> genere = generiService.getNewGenereByDescrizione(descrizione);
        if(descrizione.length() < 1 ) {
            throw new NotFoundException("Descrizione non fornita");
        }
        if(descrizione == null || descrizione.length() < 3) {
            throw new BadRequestException("Genere non trovato");
        }
        return genere;
    }

    public Generi getNewGenereByGenere(Generi generi) throws BadRequestException, NotFoundException {
        generiService.getNewGenereByGenere(generi);
        if(generi.getDescrizione().length() < 1 ) {
            throw new NotFoundException("Descrizione non fornita");
        }
        if(generi == null || generi.getDescrizione().length() < 3) {
            throw new BadRequestException("Genere non trovato");
        }
        return generi;
    }
}
