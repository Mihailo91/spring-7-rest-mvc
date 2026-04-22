package guru.springframework.spring_7_rest_mvc.repositories;

import guru.springframework.spring_7_rest_mvc.entities.Beer;
import guru.springframework.spring_7_rest_mvc.model.BeerStyle;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface BeerRepository extends JpaRepository<Beer, UUID> {
//    JpaRepository have flushing - because of that we dont use crud repository
    Page<Beer> findByBeerNameIsLikeIgnoreCase(String beerName, Pageable pageable);
    Page<Beer> findByBeerStyle(BeerStyle beerStyles, Pageable pageable);
    Page<Beer> findByBeerNameIsLikeIgnoreCaseAndBeerStyle(String s, BeerStyle beerStyle, Pageable pageable);
}
