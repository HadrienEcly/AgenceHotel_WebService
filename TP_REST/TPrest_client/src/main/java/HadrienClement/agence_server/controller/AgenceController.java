package HadrienClement.agence_server.controller;

import HadrienClement.agence_server.dto.HotelDTO;
import HadrienClement.agence_server.metier.Ville;
import HadrienClement.agence_server.service.AgenceService;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.HashMap;

@RestController
@RequestMapping("/agence")
public class AgenceController {

    private final AgenceService agenceService;

    public AgenceController(AgenceService agenceService){
        this.agenceService = agenceService;
    }

    @GetMapping("/dispo")
    public HashMap<HotelDTO,Boolean> checkDispo(@RequestParam Ville ville,
                                                @RequestParam int nbrLits,
                                                @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate dateD,
                                                @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)LocalDate dateF
                                                ){
        return agenceService.rechercherDispo(ville,nbrLits,dateD,dateF);
    }
}
