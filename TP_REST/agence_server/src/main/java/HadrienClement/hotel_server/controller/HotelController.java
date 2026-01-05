package HadrienClement.hotel_server.controller;

import HadrienClement.hotel_server.dto.HotelDTO;
import HadrienClement.hotel_server.service.HotelsService;
import org.springframework.cglib.core.Local;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;
import java.util.concurrent.atomic.AtomicLong;

@RestController
@RequestMapping("/hotels")
public class HotelController {

    private final HotelsService hotelService;

    //Constructeur et inject les hotels
    public HotelController(HotelsService hotels){
        this.hotelService = hotels;
    }


    //Liste de tous les hotels
    @GetMapping
    public List<HotelDTO> getHotels(){
        return hotelService.getAllHotels();
    }

    @GetMapping("/{id}/dispo")
    public boolean checkDispo(@PathVariable long id,
                              @RequestParam int nbrLits,
                              @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)LocalDate dateD,
                              @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)LocalDate dateF){
        return hotelService.isAvailable(id,nbrLits,dateD,dateF);
    }

    @GetMapping("/{id}/reserve")
    public boolean reserveHotel(@PathVariable long id,
                              @RequestParam int nbrLits,
                              @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)LocalDate dateD,
                              @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)LocalDate dateF,
                                @RequestParam String client){
        return hotelService.reserve(id,nbrLits,dateD,dateF,client);
    }
}

