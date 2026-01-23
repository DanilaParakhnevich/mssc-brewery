package by.parakhnevich.msscbrewery.web.model;

import lombok.*;

import java.util.UUID;

/**
 * Created by agallochum on 2026-01-12
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class BeerDto {

    private UUID id;
    private String beerName;
    private String beerStyle;
    private Long upc;

}
