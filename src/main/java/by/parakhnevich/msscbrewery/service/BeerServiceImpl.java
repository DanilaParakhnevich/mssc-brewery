package by.parakhnevich.msscbrewery.service;

import by.parakhnevich.msscbrewery.web.model.BeerDto;
import org.springframework.stereotype.Service;

import java.util.UUID;

/**
 * Created by agallochum on 2026-01-12
 */
@Service
public class BeerServiceImpl implements BeerService {
    @Override
    public BeerDto getBeerById(UUID beerId) {
        return BeerDto.builder()
                .id(UUID.randomUUID())
                .beerName("Alivaria 9")
                .beerStyle("Gold classic")
                .build();
    }
}
