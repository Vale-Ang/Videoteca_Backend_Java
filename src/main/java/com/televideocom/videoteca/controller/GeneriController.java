package com.televideocom.videoteca.controller;

import com.televideocom.videoteca.components.GeneriComponent;
import com.televideocom.videoteca.entity.Generi;
import com.televideocom.videoteca.entity.Interprete;
import com.televideocom.videoteca.errors.BadRequestException;
import com.televideocom.videoteca.errors.InternalServerErrorException;
import com.televideocom.videoteca.errors.NotFoundException;
import com.televideocom.videoteca.repository.GenereDescrizioneRepository;
import com.televideocom.videoteca.repository.GenereRepository;
import com.televideocom.videoteca.service.GeneriService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@CrossOrigin(origins="http://localhost:4200")
@RestController
@RequestMapping("/api/generi")
public class GeneriController {

    @Autowired
    private GenereRepository genereRepository;

    @GetMapping("/listaGeneri")
    @ResponseBody
    public ResponseEntity<?> getGeneri(){
        List<Generi> generi = genereRepository.findAll();
        return new ResponseEntity<>(generi, HttpStatus.OK);
    }
    @Autowired
    private GeneriService generiService;

    @GetMapping("/genere/{id}")
    @ResponseBody
    public ResponseEntity<?> getGenereById(@PathVariable Long id){
        Generi generi = generiService.getGenereById(id);

        if (id != null){
            if (id > 0 && id <4) {
                return new ResponseEntity<>(generi, HttpStatus.OK);
            } else {
                return new ResponseEntity<>("ID non esistente",HttpStatus.BAD_REQUEST);
            }
        } else {
            return new ResponseEntity<>("ID non fornito", HttpStatus.NOT_FOUND);
        }

    }
    @Autowired
    GenereDescrizioneRepository genereDescrizioneRepository;
    @GetMapping("/descrizioneGenere")
    @ResponseBody
    public ResponseEntity<List<Generi>> getgenereByDescrizione(@RequestParam String descrizione) {
        if (descrizione.length() < 1) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
        Generi generi = genereDescrizioneRepository.findByDescrizioneContaining(descrizione);
        if (generi == null || descrizione.length() < 3) {
            return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
        }
        return new ResponseEntity<>(HttpStatus.OK);
    }

    @Autowired
    GeneriComponent generiComponent;

    @PostMapping("/descizione")
    @ResponseBody
    public ResponseEntity<?> getGenereByDescrizione(@RequestBody String descrizione) throws BadRequestException, InternalServerErrorException, NotFoundException {
        List<Generi> genere;
        try{
            genere = generiComponent.getNewGenereByDescrizione(descrizione);
        } catch (BadRequestException ex) {
            throw new BadRequestException(ex.getMessage());
        } catch (NotFoundException exc) {
            throw new NotFoundException(exc.getMessage());
        }catch (Exception e) {
            throw new InternalServerErrorException(e.getMessage());
        }
        return new ResponseEntity<>(genere, HttpStatus.OK);
    }

    @PostMapping("/new")
    @ResponseBody
    public ResponseEntity<?> getNewGenereByGenere(@RequestBody Generi generi) throws BadRequestException, InternalServerErrorException, NotFoundException {
        try{
            generiComponent.getNewGenereByGenere(generi);
        } catch (BadRequestException ex) {
            throw new BadRequestException(ex.getMessage());
        } catch (NotFoundException exc) {
            throw new NotFoundException(exc.getMessage());
        }catch (Exception e) {
            throw new InternalServerErrorException(e.getMessage());
        }
        return new ResponseEntity<>(generi, HttpStatus.OK);
    }
}
