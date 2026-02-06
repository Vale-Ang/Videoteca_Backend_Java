package com.televideocom.videoteca.controller;

import com.televideocom.videoteca.components.FilmComponent;
import com.televideocom.videoteca.dto.*;
import com.televideocom.videoteca.entity.Film;
import com.televideocom.videoteca.entity.Generi;
import com.televideocom.videoteca.entity.Interprete;
import com.televideocom.videoteca.errors.BadRequestException;
import com.televideocom.videoteca.errors.InternalServerErrorException;
import com.televideocom.videoteca.errors.NotFoundException;
import com.televideocom.videoteca.repository.FilmRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@CrossOrigin(origins="http://localhost:4200")
@RestController
@RequestMapping("/api/film")
public class FilmController {
    @Autowired
    private FilmComponent filmComponent;

    @GetMapping("/listaFilm")
    @ResponseBody
    public ResponseEntity<?> getFilm(){
        List<FilmTitoloAnnoDto> films;
        films = filmComponent.getFilm();

        return new ResponseEntity<>(films, HttpStatus.OK);
    }

    @GetMapping("/films/{id}")
    @ResponseBody
    public ResponseEntity<?> getTitoloById(@PathVariable Long id) throws BadRequestException, NotFoundException, InternalServerErrorException {
        List<FilmTitoloAnnoDto> film;
        try{
            film = filmComponent.getTitoloById(id);
        } catch (BadRequestException ex) {
            throw new BadRequestException(ex.getMessage());
        }  catch (NotFoundException exc) {
            throw new NotFoundException(exc.getMessage());
        }catch (Exception e) {
            throw new InternalServerErrorException(e.getMessage());
        }
        return new ResponseEntity<>(film,HttpStatus.OK);
    }
    @GetMapping("/titolo")
    @ResponseBody
    public ResponseEntity<?> getTitoloByNome(@RequestParam String titolo) throws BadRequestException, NotFoundException, InternalServerErrorException {
        List<FilmTitoloAnnoDto> film;
        try{
            film = filmComponent.getTitoloByNome(titolo);
        } catch (BadRequestException ex) {
            throw new BadRequestException(ex.getMessage());
        } catch (NotFoundException exc) {
            throw new NotFoundException(exc.getMessage());
        } catch (Exception e) {
            throw new InternalServerErrorException(e.getMessage());
        }
        return new ResponseEntity<>(film,HttpStatus.OK);
    }

    @GetMapping("/anno")
    @ResponseBody
    public ResponseEntity<?> getTitoloByAnno(@RequestParam Integer anno) throws BadRequestException, NotFoundException, InternalServerErrorException {
        List<FilmTitoloAnnoDto> film;
        try{
            film = filmComponent.getTitoloByAnno(anno);
        } catch (BadRequestException ex) {
            throw new BadRequestException(ex.getMessage());
        } catch (NotFoundException exc) {
            throw new NotFoundException(exc.getMessage());
        } catch (Exception e) {
            throw new InternalServerErrorException(e.getMessage());
        }
        return new ResponseEntity<>(film,HttpStatus.OK);
    }

    @GetMapping("/genere/{descrizione}")
    @ResponseBody
    public ResponseEntity<?> getTitoloByGenere(@PathVariable String descrizione) throws BadRequestException, NotFoundException, InternalServerErrorException {
        List<FilmTitoloAnnoGenereDto> film;
        try{
            film = filmComponent.getTitoloByGenere(descrizione);
        } catch (BadRequestException ex) {
            throw new BadRequestException(ex.getMessage());
        } catch (NotFoundException exc) {
            throw new NotFoundException(exc.getMessage());
        } catch (Exception e) {
            throw new InternalServerErrorException(e.getMessage());
        }
        return new ResponseEntity<>(film,HttpStatus.OK);
    }

    @GetMapping("/genereId/{id}")
    @ResponseBody
    public ResponseEntity<?> getTitoloByIdGenere(@PathVariable Long id) throws BadRequestException, NotFoundException, InternalServerErrorException {
        List<FilmTitoloAnnoGenereDto> film;
        try{
            film = filmComponent.getTitoloByIdGenere(id);
        } catch (BadRequestException ex) {
            throw new BadRequestException(ex.getMessage());
        } catch (NotFoundException exc) {
            throw new NotFoundException(exc.getMessage());
        } catch (Exception e) {
            throw new InternalServerErrorException(e.getMessage());
        }
        return new ResponseEntity<>(film,HttpStatus.OK);
    }

    @GetMapping("/actor")
    @ResponseBody
    public ResponseEntity<?> getTitoloByActor(@RequestParam String nome, String cognome) throws BadRequestException, NotFoundException, InternalServerErrorException {
        List<FilmTitoloAnnoAttoreDto> film;
        try{
            film = filmComponent.getTitoloByActor(nome, cognome);
        } catch (BadRequestException ex) {
            throw new BadRequestException(ex.getMessage());
        } catch (NotFoundException exc) {
            throw new NotFoundException(exc.getMessage());
        } catch (Exception e) {
            throw new InternalServerErrorException(e.getMessage());
        }
        return new ResponseEntity<>(film,HttpStatus.OK);
    }

    @GetMapping("/listaFilmCompleta")
    @ResponseBody
    public ResponseEntity<?> getListaTitoliCompleta(){
        List<FilmTitoloAnnoAttoreGenereDto> films;
        films = filmComponent.getListaTitoliCompleta();

        return new ResponseEntity<>(films, HttpStatus.OK);
    }

    @GetMapping("/filmCompleto")
    @ResponseBody
    public ResponseEntity<?> getTitoloCompletoById(@RequestParam Long id) throws BadRequestException, NotFoundException, InternalServerErrorException {
        List<FilmTitoloAnnoAttoreGenereDto> film;
        try{
            film = filmComponent.getTitoloCompletoById(id);
        } catch (BadRequestException ex) {
            throw new BadRequestException(ex.getMessage());
        } catch (NotFoundException exc) {
            throw new NotFoundException(exc.getMessage());
        } catch (Exception e) {
            throw new InternalServerErrorException(e.getMessage());
        }
        return new ResponseEntity<>(film,HttpStatus.OK);
    }

    @PostMapping(value = "/new", consumes = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<?> getNewFilm(@RequestBody FilmTitoloAnnoDtoAttoreDtoGenereDto filmDto) throws BadRequestException,  InternalServerErrorException {
        List<FilmTitoloAnnoAttoreGenereDto> filmsDto;
        try{
            filmDto = filmComponent.getNewFilm(filmDto);
        } catch (BadRequestException ex) {
            throw new BadRequestException(ex.getMessage());
        }catch (Exception e) {
            throw new InternalServerErrorException(e.getMessage());
        }
        return new ResponseEntity<>(filmDto, HttpStatus.OK);
    }

    @PostMapping(value = "/modifica", consumes = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<?> getUpdateFilm(@RequestBody FilmTitoloAnnoDtoAttoreDtoGenereDto filmDto) throws BadRequestException,  InternalServerErrorException {
        List<FilmTitoloAnnoAttoreGenereDto> filmsDto;
        try{
            filmDto = filmComponent.getUpadeFilm(filmDto);
        } catch (BadRequestException ex) {
            throw new BadRequestException(ex.getMessage());
        }catch (Exception e) {
            throw new InternalServerErrorException(e.getMessage());
        }
        return new ResponseEntity<>(filmDto, HttpStatus.OK);
    }

}
