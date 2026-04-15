package guru.springframework.spring_7_rest_mvc.services;

import guru.springframework.spring_7_rest_mvc.model.Beer;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface BeerService {

    void patchById(UUID beerId, Beer beer);
    void deleteBeer(UUID beerId);
    void updateBeerById(UUID beerId, Beer beer);
    Beer saveBeer(Beer beer);
    List<Beer> getAllBeers();
    Optional<Beer> getBeerById(UUID id);

}
