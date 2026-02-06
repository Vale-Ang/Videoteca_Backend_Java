package com.televideocom.videoteca.components;

import com.televideocom.videoteca.dto.*;
import com.televideocom.videoteca.entity.Film;
import com.televideocom.videoteca.entity.Generi;
import com.televideocom.videoteca.entity.Interprete;
import com.televideocom.videoteca.errors.BadRequestException;
import com.televideocom.videoteca.errors.NotFoundException;
import com.televideocom.videoteca.repository.FilmRepository;
import com.televideocom.videoteca.repository.FilmRepositoryProva;
import com.televideocom.videoteca.service.FilmService;
import com.televideocom.videoteca.service.GeneriService;
import com.televideocom.videoteca.service.InterpreteService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.*;
import java.util.stream.Collectors;

@Component
public class FilmComponent {

    @Autowired
    FilmService filmService;
    @Autowired
    GeneriService generiService;
    @Autowired
    InterpreteService interpreteService;

    public List<FilmTitoloAnnoDto> getFilm()  {
        List<FilmTitoloAnnoDto> films = filmService.getFilm();
        return films;
    }

    public List<FilmTitoloAnnoDto> getTitoloById(Long id) throws BadRequestException, NotFoundException {
        List<FilmTitoloAnnoDto> film = filmService.getTitoloById(id);
        if((id < 1 )) {
            throw new NotFoundException("Id non fornito");
        }
        if(film == null || film.isEmpty()) {
            throw new BadRequestException("Film non trovato");
        }
        return film;
    }

    public List<FilmTitoloAnnoDto> getTitoloByNome(String titolo) throws BadRequestException, NotFoundException {
        List<FilmTitoloAnnoDto> film = filmService.getTitoloByNome(titolo);
        if((titolo == null || titolo.length()<1 )) {
            throw new NotFoundException("Titolo non fornito");
        }
        if(film.isEmpty()) {
            throw new BadRequestException("Titolo non trovato");
        }
        return film;
    }

    public List<FilmTitoloAnnoDto> getTitoloByAnno(Integer anno) throws BadRequestException, NotFoundException {
        List<FilmTitoloAnnoDto> film = filmService.getTitoloByAnno(anno);
        if((anno == null)) {
            throw new NotFoundException("Anno non fornito");
        }
        if(film.isEmpty()) {
            throw new BadRequestException("Anno non trovato");
        }
        return film;
    }

    public List<FilmTitoloAnnoGenereDto> getTitoloByGenere(String descrizione) throws BadRequestException, NotFoundException {
        List<FilmTitoloAnnoGenereDto> film = filmService.getTitoloByGenere(descrizione);
        if((descrizione == null )) {
            throw new NotFoundException("Genere non fornito");
        }
        if(film.isEmpty() || film == null) {
            throw new BadRequestException("Genere non trovato");
        }
        return film;
    }

    public List<FilmTitoloAnnoGenereDto> getTitoloByIdGenere(Long id) throws BadRequestException, NotFoundException {
        List<FilmTitoloAnnoGenereDto> film = filmService.getTitoloByIdGenere(id);
        if(id < 1 ) {
            throw new NotFoundException("Genere non fornito");
        }
        if(film.isEmpty() || film == null) {
            throw new BadRequestException("Genere non trovato");
        }
        return film;
    }

    public List<FilmTitoloAnnoAttoreDto> getTitoloByActor(String nome, String cognome) throws BadRequestException, NotFoundException {
        List<FilmTitoloAnnoAttoreDto> film = filmService.getTitoloByActor(nome, cognome);
        if (nome.length() < 1 || cognome.length() <1 ) {
            throw new NotFoundException("Interprete non fornito");
        }
        if (film.isEmpty() || film == null) {
            throw new BadRequestException("Interprete non trovato");
        }
        return film;
    }

    public List<FilmTitoloAnnoAttoreGenereDto> getListaTitoliCompleta()  {
        List<FilmTitoloAnnoAttoreGenereDto> films = filmService.getListaTitoliCompleta();
        return films;
    }

    public List<FilmTitoloAnnoAttoreGenereDto> getTitoloCompletoById(Long id) throws BadRequestException, NotFoundException {
        List<FilmTitoloAnnoAttoreGenereDto> film = filmService.getTitoloCompletoById(id);
        if (id == null ) {
            throw new NotFoundException("Id non fornito");
        }
        if (film.isEmpty() || film == null) {
            throw new BadRequestException("Film non trovato");
        }
        return film;
    }

    public FilmTitoloAnnoDtoAttoreDtoGenereDto getNewFilm(FilmTitoloAnnoDtoAttoreDtoGenereDto filmDto) throws BadRequestException {
        if (checkGeneri(filmDto.getGenere())) {
            if (checkInterpreti(filmDto.getInterprete())){
                if (checkFilm(filmDto)) {
                    Film film = createEntity (filmDto);
                    return entityToDto(film);
                } else {
                    throw new BadRequestException("Film inviato non corretto");
                }
            } else {
                throw new BadRequestException("Interpreti inviati non corretti");
            }
        } else {
            throw new BadRequestException("Genere inviato non corretto");
        }
    }

    private boolean checkGeneri(GenereDto genereDto){
        if (genereDto != null) {
            if (genereDto.getDescrizione() == null){
                return false;
            }
            return true;
        } else {
            return  false;
        }
    }

    private boolean checkInterpreti(List<InterpreteDto> interpretiDto) {
        if (interpretiDto != null && !interpretiDto.isEmpty()){
            for (InterpreteDto interpreteDto: interpretiDto) {
                if (interpreteDto.getNome() == null) {
                    return false;
                } else if (interpreteDto.getCognome() == null) {
                    return false;
                }
            }
            return true;
        } else {
            return false;
        }
    }

    private boolean checkFilm (FilmTitoloAnnoDtoAttoreDtoGenereDto filmDto) {
        if (filmDto.getTitolo() == null) {
            return false;
        } else if (filmDto.getAnno() == null) {
            return false;
        }
        return true;
    }

    private Film createEntity (FilmTitoloAnnoDtoAttoreDtoGenereDto filmDto) {
        Generi genere = createGeneriEntity(filmDto.getGenere());
        List<Interprete> interpreti = createInterpretiEntity(filmDto.getInterprete());
        Film myFilm = new Film();
        myFilm.setTitolo(filmDto.getTitolo());
        myFilm.setAnno(filmDto.getAnno());
        myFilm.setActor(interpreti);
        myFilm.setGenere(genere);
        return filmService.save(myFilm);
    }

    private Generi createGeneriEntity(GenereDto genereDto) {
        List<Generi> checkGenere = generiService.getNewGenereByDescrizione(genereDto.getDescrizione());
        if (checkGenere != null && !checkGenere.isEmpty()) {
            return checkGenere.get(0);
        } else {
            Generi myGenere = new Generi();
            myGenere.setId(myGenere.getId());
            myGenere.setDescrizione(myGenere.getDescrizione());
            return generiService.getNewGenereByGenere(myGenere);
        }
    }

    private List<Interprete> createInterpretiEntity(List<InterpreteDto> interpretiDto){
     List<Interprete> newInterpreti = new ArrayList<>();
     for (InterpreteDto interpreteDto:interpretiDto){
         Interprete newInterprete = interpreteService.getInterpreteByNomeAndCognome(interpreteDto.getNome(), interpreteDto.getCognome());
         if (newInterprete == null) {
             newInterprete = new Interprete();
             newInterprete.setNome(interpreteDto.getNome());
             newInterprete.setCognome(interpreteDto.getCognome());
             newInterprete = interpreteService.getNewInterpreteByInterprete(newInterprete);
         }
         newInterpreti.add(newInterprete);
     }
     return newInterpreti;
    }

    private FilmTitoloAnnoDtoAttoreDtoGenereDto entityToDto(Film film){
        GenereDto genereDto = createGeneriDto(film.getGenere());
        List<InterpreteDto> interpretiDto = createInterpretiDto(film.getActor());
        FilmTitoloAnnoDtoAttoreDtoGenereDto myFilmDto = new FilmTitoloAnnoDtoAttoreDtoGenereDto();
        myFilmDto.setId(film.getId());
        myFilmDto.setTitolo(film.getTitolo());
        myFilmDto.setAnno(film.getAnno());
        myFilmDto.setInterprete(interpretiDto);
        myFilmDto.setGenere(genereDto);
        return myFilmDto;
    }

    private GenereDto createGeneriDto(Generi genere) {
        GenereDto myGenereDto = new GenereDto();
        myGenereDto.setId(genere.getId());
        myGenereDto.setDescrizione(genere.getDescrizione());
        return myGenereDto;
    }

    private List<InterpreteDto> createInterpretiDto(List<Interprete> interpreti){
        List<InterpreteDto> myInterpreti = new ArrayList<>();
        for(Interprete interprete:interpreti ) {
            InterpreteDto newInterpreteDto = new InterpreteDto();
            newInterpreteDto.setId(interprete.getId());
            newInterpreteDto.setNome(interprete.getNome());
            newInterpreteDto.setCognome(interprete.getCognome());
            myInterpreti.add(newInterpreteDto);
        }
        return myInterpreti;
    }

    public FilmTitoloAnnoDtoAttoreDtoGenereDto getUpadeFilm(FilmTitoloAnnoDtoAttoreDtoGenereDto filmDto) throws BadRequestException {
        if (checkGeneri(filmDto.getGenere())) {
            if (checkInterpreti(filmDto.getInterprete())){
                if (checkModificaFilm(filmDto)) {
                    Film film = createModificaEntity (filmDto);
                    return entityToDto(film);
                } else {
                    throw new BadRequestException("Film inviato non corretto");
                }
            } else {
                throw new BadRequestException("Interpreti inviati non corretti");
            }
        } else {
            throw new BadRequestException("Genere inviato non corretto");
        }
    }

    private boolean checkModificaFilm (FilmTitoloAnnoDtoAttoreDtoGenereDto filmDto) {
        if (filmDto.getId() == null) {
            return false;
        } else if (filmDto.getTitolo() == null) {
            return false;
        } else if (filmDto.getAnno() == null) {
            return false;
        }
        return true;
    }

    private Film createModificaEntity (FilmTitoloAnnoDtoAttoreDtoGenereDto filmDto) {
        Generi genere = createGeneriEntity(filmDto.getGenere());
        List<Interprete> interpreti = createInterpretiEntity(filmDto.getInterprete());
        Film myFilm = new Film();
        myFilm.setId(filmDto.getId());
        myFilm.setTitolo(filmDto.getTitolo());
        myFilm.setAnno(filmDto.getAnno());
        myFilm.setActor(interpreti);
        myFilm.setGenere(genere);
        return filmService.save(myFilm);
    }
}
