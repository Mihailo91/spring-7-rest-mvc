package guru.springframework.spring_7_rest_mvc.repositories;

import guru.springframework.spring_7_rest_mvc.entities.Beer;
import guru.springframework.spring_7_rest_mvc.model.BeerStyle;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.UUID;

public interface BeerRepository extends JpaRepository<Beer, UUID> {
//    JpaRepository have flushing - because of that we dont use crud repository
    List<Beer> findByBeerNameIsLikeIgnoreCase(String beerName);
    List<Beer> findByBeerStyle(BeerStyle beerStyles);
    List<Beer> findByBeerNameIsLikeIgnoreCaseAndBeerStyle(String s, BeerStyle beerStyle);
}
