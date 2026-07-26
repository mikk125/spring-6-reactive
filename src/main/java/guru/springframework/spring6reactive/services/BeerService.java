package guru.springframework.spring6reactive.services;

import guru.springframework.spring6reactive.models.BeerDTO;
import org.springframework.http.ResponseEntity;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

public interface BeerService {

    Flux<BeerDTO> listBeers();

    Mono<BeerDTO> getById(Integer beerId);

    Mono<BeerDTO> saveNewBeer(BeerDTO beerDTO);

    Mono<BeerDTO> updateBeer(int beerId, BeerDTO beerDTO);

    Mono<Void> deleteById(Integer beerId);

}
