package guru.springframework.spring_7_rest_mvc.controller;

import guru.springframework.spring_7_rest_mvc.model.Beer;
import guru.springframework.spring_7_rest_mvc.services.BeerService;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.UUID;

@Slf4j
@AllArgsConstructor
@RestController
@RequestMapping("/api/v1/beer")
public class BeerController {

    private final BeerService beerService;

    @RequestMapping(method = RequestMethod.GET)
    public List<Beer> getAllBeers() {
        return beerService.getAllBeers();
    }

    @RequestMapping(value = "{berId}", method = RequestMethod.GET)
    public Beer getBeerById(@PathVariable("berId") UUID berId) {
        log.debug("Get Beer by ID if controller was called");

        return beerService.getBeerById(berId);
    }
}
