package HadrienClement.agence_server.controller;

import HadrienClement.agence_server.dto.HotelDTO;
import HadrienClement.agence_server.dto.HotelDispoDTO;
import HadrienClement.agence_server.metier.Ville;
import HadrienClement.agence_server.service.AgenceService;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.HashMap;
import java.util.List;

@RestController
@RequestMapping("/agence")
public class AgenceController {

    private final AgenceService agenceService;

    public AgenceController(AgenceService agenceService){
        this.agenceService = agenceService;
    }

    @GetMapping
    public String getNom(){
        return agenceService.getNom();
    }

    @GetMapping("/dispo")
    public List<HotelDispoDTO> checkDispo(@RequestParam Ville ville,
                                          @RequestParam int nbrLits,
                                          @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate dateD,
                                          @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)LocalDate dateF
                                                ){
        return agenceService.rechercherDispo(ville,nbrLits,dateD,dateF);
    }

    @GetMapping("/reserve")
    public boolean reserve(@RequestParam long id,
                           @RequestParam int nbrLits,
                           @RequestParam LocalDate dateD,
                           @RequestParam LocalDate dateF,
                           @RequestParam String client
                           ){
        return agenceService.reserver(id,nbrLits,dateD,dateF,client);
    }
}
