package by.parakhnevich.msscbrewery.service;

import by.parakhnevich.msscbrewery.web.model.BeerDto;

import java.util.UUID;

/**
 * Created by agallochum on 2026-01-12
 */
public interface BeerService {
    BeerDto getBeerById(UUID beerId);
}
