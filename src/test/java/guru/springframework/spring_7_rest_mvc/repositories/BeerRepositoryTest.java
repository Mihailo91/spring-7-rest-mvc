package guru.springframework.spring_7_rest_mvc.repositories;

import guru.springframework.spring_7_rest_mvc.bootstrap.BootstrapData;
import guru.springframework.spring_7_rest_mvc.entities.Beer;
import guru.springframework.spring_7_rest_mvc.model.BeerStyle;
import guru.springframework.spring_7_rest_mvc.services.BeerCsvServiceImpl;
import jakarta.validation.ConstraintViolationException;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;
import org.springframework.context.annotation.Import;
import org.springframework.data.domain.Page;

import java.math.BigDecimal;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.assertThrows;

@DataJpaTest
@Import({BootstrapData.class, BeerCsvServiceImpl.class}) //it is not loaded automatically into test context
class BeerRepositoryTest {

    @Autowired
    BeerRepository beerRepository;


    @Test
    void testGetBeerListByName(){
        Page<Beer> page = beerRepository.findByBeerNameIsLikeIgnoreCase("%IPA%", null);
        assertThat(page.getContent().size()).isEqualTo(336);
    }

    @Test
    void testGetBeerListByBeerStyle(){
        Page<Beer> page = beerRepository.findByBeerStyle(BeerStyle.IPA, null);
        assertThat(page.getContent().size()).isEqualTo(548);
    }

    @Test
    void testSaveBeerBeerNameToLong() {

        assertThrows(ConstraintViolationException.class, () -> {
            Beer savedBeer = beerRepository.save(Beer.builder()
                    .beerName("Mihailovasdfasdfasdfasdfasdfasdfasdfasdfasdfasdfasdfasdddddddddddddddddddddddddddddddddddddff")
                    .beerStyle(BeerStyle.PALE_ALE)
                    .upc("123134412")
                    .price(new BigDecimal("11.99"))
                    .build());
            //There test session is completed fast and we dont see the result. it is like lazy save
            //Because of that we use  beerRepository.flush();
            beerRepository.flush();
        });
    }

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