package com.televideocom.videoteca.controller;

import com.televideocom.videoteca.components.InterpreteComponent;
import com.televideocom.videoteca.entity.Generi;
import com.televideocom.videoteca.entity.Interprete;
import com.televideocom.videoteca.errors.BadRequestException;
import com.televideocom.videoteca.errors.InternalServerErrorException;
import com.televideocom.videoteca.errors.NotFoundException;
import com.televideocom.videoteca.repository.InterpreteRepository;

import com.televideocom.videoteca.service.InterpreteService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@CrossOrigin(origins="http://localhost:4200")
@RestController
@RequestMapping("/api/interprete")
public class InterpreteController {

    @Autowired
    private InterpreteComponent interpreteComponent;

    @GetMapping("/listaInterprete")
    @ResponseBody
    public ResponseEntity<?> getInterprete(){
       // List<Interprete> interpreti = interpreteRepository.findAll();
        List<Interprete> interpreti;
        interpreti = interpreteComponent.getInterprete();

        return new ResponseEntity<>(interpreti, HttpStatus.OK);
    }

    @GetMapping("/interpreti/{id}")
    @ResponseBody
    public ResponseEntity<?> getIterpretiId(@PathVariable Long id) throws BadRequestException, NotFoundException, InternalServerErrorException {
        Interprete interprete;
        try{
           interprete = interpreteComponent.getInterpreteById(id);
        } catch (BadRequestException ex) {
            throw new BadRequestException(ex.getMessage());
        } catch (NotFoundException exc) {
            throw new NotFoundException(exc.getMessage());
        } catch (Exception e) {
            throw new InternalServerErrorException(e.getMessage());
        }
        return new ResponseEntity<>(interprete,HttpStatus.OK);
    }

    @GetMapping("/nomecognome")
    @ResponseBody
    public ResponseEntity<?> getInterpreteByNomeAndCognome(@RequestParam String nome, String cognome) throws BadRequestException, NotFoundException, InternalServerErrorException {
        Interprete interprete;
        try{
            interprete = interpreteComponent.getInterpreteByNomeAndCognome( nome, cognome);
        } catch (BadRequestException ex) {
            throw new BadRequestException(ex.getMessage());
        } catch (NotFoundException exc) {
            throw new NotFoundException(exc.getMessage());
        }catch (Exception e) {
            throw new InternalServerErrorException(e.getMessage());
        }
        return new ResponseEntity<>(interprete, HttpStatus.OK);
    }

    @PostMapping("/new")
    @ResponseBody
    public ResponseEntity<?> getNewInterpreteByInterprete(@RequestBody Interprete interprete) throws BadRequestException, NotFoundException, InternalServerErrorException {
        try{
            interpreteComponent.getNewInterpreteByInterprete(interprete);
        } catch (BadRequestException ex) {
            throw new BadRequestException(ex.getMessage());
        } catch (NotFoundException exc) {
            throw new NotFoundException(exc.getMessage());
        }catch (Exception e) {
            throw new InternalServerErrorException(e.getMessage());
        }
        return new ResponseEntity<>(interprete, HttpStatus.OK);
    }
}

