package guru.springframework.spring_7_rest_mvc.services;

import guru.springframework.spring_7_rest_mvc.model.BeerDTO;
import guru.springframework.spring_7_rest_mvc.model.BeerStyle;
import org.springframework.data.domain.Page;

import java.util.Optional;
import java.util.UUID;

public interface BeerService {

    void patchById(UUID beerId, BeerDTO beer);
    boolean deleteBeer(UUID beerId);
    Optional<BeerDTO> updateBeerById(UUID beerId, BeerDTO beer);
    BeerDTO saveBeer(BeerDTO beer);
    Page<BeerDTO> getAllBeers(String beerName, BeerStyle beerStyle, Boolean showInventory, Integer pageNumber, Integer pageSize);
    Optional<BeerDTO> getBeerById(UUID id);

}
