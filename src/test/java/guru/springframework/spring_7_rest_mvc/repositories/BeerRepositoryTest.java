package guru.springframework.spring_7_rest_mvc.repositories;

import guru.springframework.spring_7_rest_mvc.entities.Beer;
import guru.springframework.spring_7_rest_mvc.model.BeerStyle;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;

import java.math.BigDecimal;

import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest
class BeerRepositoryTest {

    @Autowired
    BeerRepository beerRepository;

//    @Test
//    void testSaveBeerBeerNameToLong() {
//        Beer savedBeer = beerRepository.save(Beer.builder()
//                .beerName("Mihailovo pivo")
//                .beerStyle(BeerStyle.PALE_ALE)
//                .upc("123134412")
//                .price(new BigDecimal("11.99"))
//                .build());
//        //There test session is completed fast and we dont see the result. it is like lazy save
//        //Because of that we use  beerRepository.flush();
//        beerRepository.flush();
//
//        assertThat(savedBeer).isNotNull();
//        assertThat(savedBeer.getId()).isNotNull();
//    }

    @Test
    void testSaveBeer() {
        Beer savedBeer = beerRepository.save(Beer.builder()
                .beerName("Mihailovo pivo")
                .beerStyle(BeerStyle.PALE_ALE)
                .upc("123134412")
                .price(new BigDecimal("11.99"))
                .build());
        //There test session is completed fast and we dont see the result. it is like lazy save
        //Because of that we use  beerRepository.flush();
        beerRepository.flush();

        assertThat(savedBeer).isNotNull();
        assertThat(savedBeer.getId()).isNotNull();
    }
}